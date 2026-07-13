package com.liyu.guardian.data.model

import androidx.compose.runtime.Immutable

/**
 * 论坛帖子
 *
 * 用于社区论坛，家属之间交流老人护理经验、安全注意事项等。
 *
 * @property id 唯一标识
 * @property authorName 作者昵称
 * @property authorAvatarInitials 作者头像占位字母
 * @property title 帖子标题
 * @property content 帖子正文摘要
 * @property timeText 发布时间文本
 * @property likeCount 点赞数
 * @property commentCount 评论数
 * @property tags 标签列表（如"走失预防"、"护理经验"）
 */
@Immutable
data class ForumPost(
    val id: Long,
    val authorName: String,
    val authorAvatarInitials: String,
    val title: String,
    val content: String,
    val timeText: String,
    val likeCount: Int,
    val commentCount: Int,
    val tags: List<String> = emptyList(),
)
