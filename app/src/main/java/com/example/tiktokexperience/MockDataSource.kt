package com.example.tiktokexperience

object MockDataSource {

    fun loadPage(page: Int, pageSize: Int = 20): List<ExperienceItem> {
        val list = mutableListOf<ExperienceItem>()

        val images = listOf(
            "https://picsum.photos/400/600?random=${page}1",
            "https://picsum.photos/400/500?random=${page}2",
            "https://picsum.photos/400/650?random=${page}3",
            "https://picsum.photos/400/550?random=${page}4",
            "https://picsum.photos/400/700?random=${page}5"
        )

        val avatars = listOf(
            "https://i.pravatar.cc/150?img=1",
            "https://i.pravatar.cc/150?img=2",
            "https://i.pravatar.cc/150?img=3",
            "https://i.pravatar.cc/150?img=4",
            "https://i.pravatar.cc/150?img=5"
        )

        for (i in 0 until pageSize) {
            val id = (page - 1) * pageSize + i
            list.add(
                ExperienceItem(
                    id = id,
                    imageUrl = images.random(),
                    title = "这是第 $id 条经验内容，模拟标题展示",
                    avatarUrl = avatars.random(),
                    userName = "用户 $id",
                    likeCount = (0..999).random()
                )
            )
        }
        return list
    }
}
