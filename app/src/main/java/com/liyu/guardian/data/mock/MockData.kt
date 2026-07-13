package com.liyu.guardian.data.mock

import com.liyu.guardian.data.model.AlertLevel
import com.liyu.guardian.data.model.AlertRecord
import com.liyu.guardian.data.model.DeviceConnectionStatus
import com.liyu.guardian.data.model.DeviceInfo
import com.liyu.guardian.data.model.ElderlyProfile
import com.liyu.guardian.data.model.ForumPost
import com.liyu.guardian.data.model.GeoFence
import com.liyu.guardian.data.model.HealthSnapshot
import com.liyu.guardian.data.model.SafetyStatus

/**
 * 模拟数据仓库
 *
 * 提供全部演示用的模拟数据，无需真实后端。
 * 后续接入真实服务端时，用 Repository 实现替换此类即可。
 */
object MockData {

    /** 当前监护的老人档案 — 第一位 */
    val elderlyProfile = ElderlyProfile(
        id = 1L,
        name = "李建国",
        age = 78,
        relationship = "父亲",
        avatarInitials = "建",
        conditionNote = "轻度认知障碍，记忆力减退",
        currentLocation = "阳光小区 3 栋 附近",
        safetyStatus = SafetyStatus.SAFE,
        latitude = 39.9410,
        longitude = 116.4520,
    )

    /** 当前监护的老人档案 — 第二位 */
    val elderlyProfile2 = ElderlyProfile(
        id = 2L,
        name = "王秀兰",
        age = 75,
        relationship = "母亲",
        avatarInitials = "秀",
        conditionNote = "高血压，需定期服药",
        currentLocation = "人民公园东门",
        safetyStatus = SafetyStatus.SAFE,
        latitude = 39.9054,
        longitude = 116.3976,
    )

    /** 多人守护列表 */
    val elderlyProfiles = listOf(elderlyProfile, elderlyProfile2)

    /** 设备信息（安全态） */
    val deviceInfoSafe = DeviceInfo(
        model = DeviceInfo.MODEL_LY01,
        batteryLevel = 85,
        signalLevel = 4,
        standbyDays = 6,
        connectionStatus = DeviceConnectionStatus.ONLINE,
    )

    /** 安全区域列表 */
    val geoFences = listOf(
        GeoFence(id = 1, name = "家", address = "阳光小区 3 栋", radiusMeters = 300),
        GeoFence(id = 2, name = "菜市场", address = "社区便民市场", radiusMeters = 150),
        GeoFence(id = 3, name = "公园", address = "人民公园东门", radiusMeters = 500),
    )

    /** 最近定位时间文本 */
    const val lastLocationTime = "刚刚更新"

    /** 当前定位地点描述（安全态） */
    const val currentLocationSafe = "阳光小区 3 栋 附近"

    /** 当前定位地点描述（危险态） */
    const val currentLocationDanger = "建设南路 1.2 公里处"

    /** 预警记录列表 */
    val alertRecords: List<AlertRecord> = listOf(
        AlertRecord(
            id = 1,
            level = AlertLevel.INFO,
            title = "手环已开机",
            detail = "手环已开机，定位服务正常启动，开始守护。",
            timeText = "2026-06-22 08:30",
            locationText = "阳光小区 3 栋",
        ),
        AlertRecord(
            id = 2,
            level = AlertLevel.WARNING,
            title = "电量提醒",
            detail = "手环电量低于 30%，请及时充电以保持持续守护。",
            timeText = "2026-06-21 19:42",
            locationText = "阳光小区 3 栋",
        ),
        AlertRecord(
            id = 3,
            level = AlertLevel.CRITICAL,
            title = "超出安全区域",
            detail = "老人超出安全区域，已发送提醒给家属。",
            timeText = "2026-06-20 14:18",
            locationText = "建设南路",
        ),
        AlertRecord(
            id = 4,
            level = AlertLevel.INFO,
            title = "已返回安全区域",
            detail = "老人已返回安全区域内，守护状态恢复正常。",
            timeText = "2026-06-20 15:05",
            locationText = "阳光小区 3 栋",
        ),
        AlertRecord(
            id = 5,
            level = AlertLevel.WARNING,
            title = "长时间静止",
            detail = "老人在同一位置停留超过 30 分钟，已发送提醒。",
            timeText = "2026-06-19 10:22",
            locationText = "人民公园东门",
        ),
    )

    /** 生成一条越界预警记录（模拟预警时动态插入） */
    fun createOutOfZoneAlert(timeText: String): AlertRecord = AlertRecord(
        id = System.currentTimeMillis(),
        level = AlertLevel.CRITICAL,
        title = "超出安全区域",
        detail = "老人超出安全区域，已发送提醒给家属，请尽快确认老人状态。",
        timeText = timeText,
        locationText = currentLocationDanger,
    )

    /** 健康数据快照 */
    val healthSnapshot = HealthSnapshot(
        heartRate = 72,
        steps = 4280,
        bloodOxygen = 97,
        bloodPressureSystolic = 128,
        bloodPressureDiastolic = 82,
        trendHeartRate = listOf(70, 74, 68, 72, 76, 71, 72),
        trendSteps = listOf(3200, 5100, 2800, 4400, 6200, 3900, 4280),
    )

    /** 当前安全状态（初始） */
    val initialSafetyStatus = SafetyStatus.SAFE

    /** 社区论坛帖子列表 */
    val forumPosts: List<ForumPost> = listOf(
        ForumPost(
            id = 1L,
            authorName = "守候的星光",
            authorAvatarInitials = "星",
            title = "父亲走失后被找回，分享几点经验",
            content = "上周父亲独自出门后走失，好在手环定位及时找到。建议大家一定设置好安全区域，手环电量低于30%就赶紧充电……",
            timeText = "2 小时前",
            likeCount = 128,
            commentCount = 36,
            tags = listOf("走失预防", "经验分享"),
        ),
        ForumPost(
            id = 2L,
            authorName = "小棉袄",
            authorAvatarInitials = "棉",
            title = "老人防走失手环选购指南（2026版）",
            content = "对比了市面上5款主流手环，从续航、定位精度、防水等级、佩戴舒适度几个维度做了详细评测，希望帮到大家……",
            timeText = "5 小时前",
            likeCount = 256,
            commentCount = 82,
            tags = listOf("设备选购", "手环评测"),
        ),
        ForumPost(
            id = 3L,
            authorName = "平凡之路",
            authorAvatarInitials = "凡",
            title = "认知障碍老人日常护理心得",
            content = "母亲确诊轻度认知障碍两年了，总结了一些日常护理方法：固定作息、门口贴提示卡片、随身携带联系卡……",
            timeText = "昨天",
            likeCount = 89,
            commentCount = 24,
            tags = listOf("护理经验", "认知障碍"),
        ),
        ForumPost(
            id = 4L,
            authorName = "南方有乔木",
            authorAvatarInitials = "乔",
            title = "安全区域设多大比较合适？",
            content = "给父亲设了300米的安全区域，但有时去菜市场就超出了。大家一般设多大？有没有按时间段动态调整的方案？",
            timeText = "昨天",
            likeCount = 45,
            commentCount = 31,
            tags = listOf("安全区域", "提问求助"),
        ),
        ForumPost(
            id = 5L,
            authorName = "暖心人",
            authorAvatarInitials = "暖",
            title = "社区互助：附近老人可以结伴出行",
            content = "我们小区几位老人情况类似，建了个群约定每天下午一起散步，既安全又能社交，老人们都很开心……",
            timeText = "3 天前",
            likeCount = 167,
            commentCount = 45,
            tags = listOf("社区互助", "社交"),
        ),
        ForumPost(
            id = 6L,
            authorName = "守护者联盟",
            authorAvatarInitials = "守",
            title = "手环电量消耗过快怎么解决？",
            content = "买了半年的手环最近电量掉得很快，一天就要充一次。有没有人遇到过同样的问题？是电池老化还是设置问题？",
            timeText = "3 天前",
            likeCount = 32,
            commentCount = 18,
            tags = listOf("设备问题", "提问求助"),
        ),
    )
}
