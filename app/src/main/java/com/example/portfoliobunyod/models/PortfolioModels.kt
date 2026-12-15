package com.example.portfolioapp

import androidx.compose.ui.graphics.Color

data class ProjectItem(
    val title: String,
    val description: String,
    val techStack: List<String>,
    val githubUrl: String,
    val accentColor: Color
)

data class UserProfile(
    val fullName: String = "Azizbek Karimov",
    val role: String = "Senior Android Developer",
    val location: String = "Toshkent, O'zbekiston",
    val bio: String = "Kotlin va Jetpack Compose yordamida tezkor, chiroyli va foydalanuvchilar uchun qulay mobil ilovalar yarataman.",
    val email: String = "azizbek.dev@example.com",
    val github: String = "https://github.com",
    val telegram: String = "https://t.me/telegram",
    val skills: List<String> = listOf(
        "Kotlin", "Jetpack Compose", "Coroutines & Flow",
        "Hilt / Dagger", "Clean Architecture", "REST API / Retrofit", "Room DB", "Git"
    ),
    val projects: List<ProjectItem> = listOf(
        ProjectItem(
            title = "PayFast Mobile",
            description = "Tezkor to'lovlar va P2P pul o'tkazmalari uchun mo'ljallangan fintech ilova.",
            techStack = listOf("Compose", "Clean Arch", "Ktor", "Biometric"),
            githubUrl = "https://github.com",
            accentColor = Color(0xFF3B82F6)
        ),
        ProjectItem(
            title = "EcoMarket Delivery",
            description = "Yangi uzilgan mahsulotlarni uyga yetkazib berish xizmati ilovasi.",
            techStack = listOf("Kotlin", "Room", "Google Maps", "Hilt"),
            githubUrl = "https://github.com",
            accentColor = Color(0xFF10B981)
        ),
        ProjectItem(
            title = "FitTrack AI",
            description = "Kunlik mashg'ulotlar va kaloriyalarni nazorat qiluvchi shaxsiy yordamchi.",
            techStack = listOf("Compose", "WorkManager", "Material 3"),
            githubUrl = "https://github.com",
            accentColor = Color(0xFF8B5CF6)
        )
    )
)