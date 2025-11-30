package com.example.tiktokexperience

data class ExperienceItem(
    val id: Int,
    val imageUrl: String,
    val title: String,
    val avatarUrl: String,
    val userName: String,
    var likeCount: Int,
    var liked: Boolean = false
)
