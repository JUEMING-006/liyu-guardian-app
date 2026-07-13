package com.liyu.guardian.ui.components

import android.graphics.DashPathEffect
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.liyu.guardian.ui.theme.Dimens
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Polygon

/**
 * osmdroid 地图 Compose 封装
 *
 * 使用 OpenStreetMap 瓦片（免费，无需 API Key），支持缩放和平移。
 * 叠加安全围栏圆（Polygon）和定位标记（Marker）。
 *
 * @param centerGeoPoint 地图中心点（GeoPoint）
 * @param zoom 初始缩放级别（默认 16）
 * @param isDanger 是否危险状态（影响围栏和标记颜色/位置）
 * @param fenceRadiusMeters 安全围栏半径（米）
 */
@Composable
fun OsmMapView(
    centerGeoPoint: GeoPoint,
    zoom: Double = 16.0,
    isDanger: Boolean = false,
    fenceRadiusMeters: Int = 300,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val cs = MaterialTheme.colorScheme

    val mapView = remember {
        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            setUseDataConnection(true)
            isHorizontalMapRepetitionEnabled = false
            isVerticalMapRepetitionEnabled = false
            controller.setZoom(zoom)
            controller.setCenter(centerGeoPoint)
        }
    }

    // 生命周期管理：onResume/onPause/onDetach
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> mapView.onResume()
                Lifecycle.Event.ON_PAUSE -> mapView.onPause()
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            mapView.onDetach()
        }
    }

    // 危险状态/中心点变化时更新 overlays
    LaunchedEffect(isDanger, centerGeoPoint, fenceRadiusMeters) {
        mapView.overlays.clear()

        val zoneColor = if (isDanger) cs.error else cs.tertiary

        // 安全围栏圆
        val polygon = Polygon(mapView).apply {
            points = Polygon.pointsAsCircle(centerGeoPoint, fenceRadiusMeters.toDouble())
            fillPaint.color = zoneColor.copy(alpha = 0.12f).toArgb()
            outlinePaint.color = zoneColor.toArgb()
            outlinePaint.strokeWidth = 3f
            outlinePaint.pathEffect = DashPathEffect(floatArrayOf(12f, 10f), 0f)
        }
        mapView.overlays.add(polygon)

        // 定位标记（危险态偏移位置）
        val pinGeoPoint = if (isDanger) {
            GeoPoint(
                centerGeoPoint.latitude + 0.003,
                centerGeoPoint.longitude + 0.002,
            )
        } else {
            centerGeoPoint
        }
        val marker = Marker(mapView).apply {
            position = pinGeoPoint
            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        }
        mapView.overlays.add(marker)

        mapView.controller.setCenter(centerGeoPoint)
        mapView.invalidate()
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(Dimens.mapHeight)
            .clip(MaterialTheme.shapes.large),
    ) {
        AndroidView(
            factory = { mapView },
            modifier = Modifier.fillMaxSize(),
        )
    }
}
