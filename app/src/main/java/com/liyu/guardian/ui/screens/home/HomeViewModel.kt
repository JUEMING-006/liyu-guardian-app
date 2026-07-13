package com.liyu.guardian.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.Immutable
import com.liyu.guardian.data.mock.MockData
import com.liyu.guardian.data.model.AlertRecord
import com.liyu.guardian.data.model.DeviceInfo
import com.liyu.guardian.data.model.ElderlyProfile
import com.liyu.guardian.data.model.SafetyStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 守护首页 UI 状态
 *
 * elderly/safetyStatus/currentLocation 从 elderlyList[selectedElderlyIndex] 派生，
 * 切换老人时自动同步展示对应状态。
 */
@Immutable
data class HomeUiState(
    val elderlyList: List<ElderlyProfile> = MockData.elderlyProfiles,
    val selectedElderlyIndex: Int = 0,
    val device: DeviceInfo = MockData.deviceInfoSafe,
    val lastUpdateTime: String = MockData.lastLocationTime,
    val alertRecords: List<AlertRecord> = MockData.alertRecords,
    val showAlertDialog: Boolean = false,
) {
    /** 当前选中的老人档案（由列表+索引派生） */
    val elderly: ElderlyProfile
        get() = elderlyList.getOrElse(selectedElderlyIndex) { elderlyList.first() }

    /** 当前安全状态（从选中老人派生） */
    val safetyStatus: SafetyStatus
        get() = elderly.safetyStatus

    /** 当前位置描述（从选中老人派生） */
    val currentLocation: String
        get() = elderly.currentLocation
}

/**
 * 守护首页 ViewModel
 *
 * 管理多人守护列表、安全状态、设备信息、预警记录，处理"模拟预警"交互。
 */
class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    /** 切换当前守护对象 */
    fun selectElderly(index: Int) {
        if (index in _uiState.value.elderlyList.indices) {
            _uiState.update { it.copy(selectedElderlyIndex = index) }
        }
    }

    /**
     * 模拟预警：切换安全态 ↔ 危险态
     *
     * - 切到危险态：选中老人的安全区域变红、定位点移出、状态徽章变红、新增预警记录、弹出预警弹窗。
     * - 切回安全态：恢复选中老人状态。
     */
    fun toggleAlert() {
        val current = _uiState.value
        if (current.safetyStatus == SafetyStatus.SAFE) {
            triggerDanger()
        } else {
            resetToSafe()
        }
    }

    private fun triggerDanger() {
        val timeText = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
        val newAlert = MockData.createOutOfZoneAlert(timeText)
        _uiState.update { state ->
            val updatedList = state.elderlyList.toMutableList()
            if (state.selectedElderlyIndex in updatedList.indices) {
                updatedList[state.selectedElderlyIndex] =
                    updatedList[state.selectedElderlyIndex].copy(
                        safetyStatus = SafetyStatus.DANGER,
                        currentLocation = MockData.currentLocationDanger,
                    )
            }
            state.copy(
                elderlyList = updatedList,
                alertRecords = listOf(newAlert) + state.alertRecords,
                showAlertDialog = true,
            )
        }
    }

    private fun resetToSafe() {
        _uiState.update { state ->
            val updatedList = state.elderlyList.toMutableList()
            if (state.selectedElderlyIndex in updatedList.indices) {
                updatedList[state.selectedElderlyIndex] =
                    updatedList[state.selectedElderlyIndex].copy(
                        safetyStatus = SafetyStatus.SAFE,
                        currentLocation = MockData.currentLocationSafe,
                    )
            }
            state.copy(
                elderlyList = updatedList,
                showAlertDialog = false,
            )
        }
    }

    /** 关闭预警弹窗 */
    fun dismissAlertDialog() {
        _uiState.update { it.copy(showAlertDialog = false) }
    }
}
