package com.app.shubhrmodh.core

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.serialization.Serializable

@Serializable
data class ContactInfo(
    val name: String,
    val title: String,
    val headline: String,
    val email: String,
    val phone: String,
    val location: String,
    val portfolioUrl: String,
    val githubUrl: String,
    val linkedinUrl: String,
    val googleDeveloperUrl: String,
    val gitlabUrl: String,
    val mediumUrl: String,
    val twitterUrl: String,
    val summary: String
)

@Serializable
data class ExperienceItem(
    val company: String,
    val role: String,
    val period: String,
    val location: String,
    val bullets: List<String>,
    val tags: List<String>
)

@Serializable
data class CoreProjectItem(
    val name: String,
    val date: String,
    val subtitle: String,
    val category: String,
    val description: String,
    val problem: String = "",
    val contribution: String = "",
    val outcome: String = "",
    val bullets: List<String>,
    val highlights: List<String>,
    val tags: List<String>,
    val githubUrl: String,
    val demoUrl: String? = null,
    val isPrivate: Boolean = false,
    val number: String = "01",
    val testCoverage: String? = null,
    val architectureDiagramUrl: String? = null,
    val screenshots: List<String> = emptyList()
)

@Serializable
data class SkillCategory(
    val title: String, val skills: List<String>
)

@Serializable
data class AchievementItem(
    val title: String, val project: String, val description: String, val tag: String
)

@Serializable
data class EducationItem(
    val institution: String,
    val degree: String,
    val period: String,
    val cgpa: String,
    val location: String
)

@Serializable
data class ContactInquiry(
    val companyName: String, val contactName: String, val email: String, val note: String
)

interface PortfolioDataSource {
    val contact: ContactInfo
    val education: EducationItem
    val experiences: List<ExperienceItem>
    val achievements: List<AchievementItem>
    val projects: List<CoreProjectItem>
    val skillCategories: List<SkillCategory>

    fun observeContact(): Flow<ContactInfo>
    fun observeEducation(): Flow<EducationItem>
    fun observeExperiences(): Flow<List<ExperienceItem>>
    fun observeAchievements(): Flow<List<AchievementItem>>
    fun observeProjects(): Flow<List<CoreProjectItem>>
    fun observeSkillCategories(): Flow<List<SkillCategory>>
}

class DefaultPortfolioDataSource : PortfolioDataSource {
    override val contact = ContactInfo(
        name = "Shubhr Modh",
        title = "Android Developer & KMP Specialist",
        headline = "Android Developer | Kotlin | Jetpack Compose | Kotlin Multiplatform",
        email = "modhshubhr53@gmail.com",
        phone = "+91 8734854335",
        location = "Surat, Gujarat, India",
        portfolioUrl = "https://portfolio-mshubhr.vercel.app/",
        githubUrl = "https://github.com/mshubhr",
        linkedinUrl = "https://www.linkedin.com/in/shubhr-modh-05b232222",
        googleDeveloperUrl = "https://g.dev/shubhr_modh",
        gitlabUrl = "https://gitlab.com/mshubhr",
        mediumUrl = "https://medium.com/@mshubhr",
        twitterUrl = "https://x.com/ShubhrM",
        summary = "Android developer with 2+ years of experience building production mobile applications using Kotlin, Jetpack Compose, REST APIs, and modern Android architecture. Experienced in application performance optimization, Firebase integrations, media playback, and developing cross-platform applications with Kotlin Multiplatform."
    )

    override val education = EducationItem(
        institution = "L. D. College of Engineering",
        degree = "Bachelor of Engineering (B.E.) in Computer Engineering",
        period = "2020 – 2024",
        cgpa = "CGPA: 7.87 / 10",
        location = "Ahmedabad, Gujarat"
    )

    override val experiences = listOf(
        ExperienceItem(
            company = "Helsy Infotech Pvt Ltd",
            role = "Android Developer",
            period = "Sep '26 – Present",
            location = "Surat, Gujarat",
            bullets = listOf(
                "Developed production Android apps from scratch using Kotlin, Jetpack Compose, Navigation 3, and MVVM architecture.",
                "Implemented sticky notifications with customized compact & expanded layouts to improve notification delivery.",
                "Built reusable UI components, including MotionLayout collapsing headers, gradient progress indicators, and custom scene transitions.",
                "Implemented Android system-level APIs: overlay permissions, full-screen intents, Wake Locks, and runtime permissions.",
                "Utilized Git and GitLab for version control, code reviews, and continuous team collaboration."
            ),
            tags = listOf(
                "Kotlin",
                "Jetpack Compose",
                "Navigation 3",
                "MVVM",
                "Sticky Notifications",
                "MotionLayout",
                "System Permissions",
                "GitLab"
            )
        ), ExperienceItem(
            company = "Differenz System Pvt Ltd",
            role = "Junior Software Engineer",
            period = "July '24 – Aug '26",
            location = "Surat, Gujarat",
            bullets = listOf(
                "Worked on Agilis, a dating application featuring match-based chat and real-time audio/video calling with Agora SDK.",
                "Implemented Firebase Cloud Messaging (FCM) notifications and AWS Rekognition biometric profile verification.",
                "Improved app startup performance by 20% and reduced production crash rates by 30% via R8 rules and profiling.",
                "Integrated Google Maps, Places, and Directions APIs for location-based search and routing.",
                "Resolved Android SDK 35/37 compatibility issues, including 16 KB page-size alignment, R8 warnings, and deprecated APIs.",
                "Fixed critical issues across 5+ production Android apps involving Room Database, ExoPlayer Media3, and WebViews."
            ),
            tags = listOf(
                "Kotlin",
                "Agora RTC",
                "FCM",
                "AWS Rekognition",
                "Google Maps",
                "SDK 35 / 37",
                "16KB Page Alignment",
                "Room",
                "ExoPlayer Media3"
            )
        )
    )

    override val achievements = listOf(
        AchievementItem(
            title = "Grand Finale Winner",
            project = "Parivartan — NFT Marketplace for Cultural Artifacts",
            description = "Won the grand finale of Azadi ka Amrit Mahotsav Hackathon 2022 out of 2000+ teams across Gujarat. Funded under SSIP 2.0 (Student Startup and Innovation Policy) by the Government of Gujarat.",
            tag = "SSIP 2.0 Funded"
        )
    )

    override val projects = listOf(
        CoreProjectItem(
            name = "ShopFlow",
            date = "Nov 2026",
            subtitle = "Modern E-Commerce Mobile Application",
            category = "ANDROID / COMMERCE",
            description = "Offline-first e-commerce Android application implementing a Single Source of Truth (SSOT) pattern with Room DB, Kotlin Flows, and Jetpack Navigation 3.",
            problem = "E-commerce apps often crash or lose cart state when network connections drop mid-checkout.",
            contribution = "Designed reactive Room DB offline caching, transactional cart state management, and type-safe Navigation 3 routing.",
            outcome = "Reliable offline shopping cart persistence validated through atomic database transactions and reactive Flow UI state observation.",
            bullets = listOf(
                "Offline-first product catalog and persistent shopping cart backed by Room DB & reactive Flows.",
                "Custom Ktor REST backend service with asynchronous Kotlin Coroutines & real-time inventory state.",
                "Declarative Compose M3 UI architecture powered by Jetpack Navigation 3 type-safe backstack."
            ),
            highlights = listOf(
                "Offline-first catalog & persistent shopping cart (Room DB)",
                "Custom Ktor REST backend service with Coroutines & Flow",
                "Jetpack Navigation 3 type-safe routing architecture"
            ),
            tags = listOf(
                "Kotlin",
                "Jetpack Compose",
                "Navigation 3",
                "Material 3",
                "Ktor",
                "Room DB",
                "Coroutines & Flow"
            ),
            githubUrl = "https://github.com/mshubhr/ShopFlow",
            demoUrl = "https://drive.google.com/file/d/1wXDTujyCYobUdN5CiXbMuE9Ky2Qn0YPC/view?usp=drive_link",
            isPrivate = false,
            number = "01",
            testCoverage = "Unit & Ktor Server Tests (:app & :server) - 100% Pass",
            architectureDiagramUrl = "https://github.com/mshubhr/ShopFlow#architecture",
            screenshots = listOf(
                "https://raw.githubusercontent.com/mshubhr/ShopFlow/main/docs/images/product_catalog.png",
                "https://raw.githubusercontent.com/mshubhr/ShopFlow/main/docs/images/product_details.png",
                "https://raw.githubusercontent.com/mshubhr/ShopFlow/main/docs/images/cart.png"
            )
        ), CoreProjectItem(
            name = "FieldSync",
            date = "Mar 2026",
            subtitle = "Cross-Platform Networking & Sync Engine",
            category = "KOTLIN MULTIPLATFORM / FIELD OPS",
            description = "Cross-platform field operations application utilizing shared Kotlin Multiplatform (KMP) architecture for business logic and data persistence.",
            problem = "Field technicians operate in remote low-connectivity zones requiring reliable bi-directional data sync.",
            contribution = "Architected a KMP shared data and networking module (sharing `:domain`, `:data`, and SQLDelight `:database` across Android, iOS, and Desktop) with a Ktor sync engine and offline queueing.",
            outcome = "Unified multiplatform business logic with resilient background sync queueing and conflict-resistant local SQLite persistence.",
            bullets = listOf(
                "Shared Kotlin Multiplatform (KMP) data layer with Ktor sync engine enabling extensive cross-platform code sharing across targets.",
                "Resilient offline queueing mechanism with automatic retry policies and SQLDelight local storage.",
                "Secure OTP authentication (Twilio/Firebase), device registration, and background state synchronization."
            ),
            highlights = listOf(
                "Shared KMP data & networking layer across platforms",
                "Ktor sync engine with resilient offline queueing",
                "OTP authentication, encrypted caching & device registration"
            ),
            tags = listOf(
                "Kotlin Multiplatform",
                "KMP",
                "Compose Multiplatform",
                "WasmJS",
                "KMP Web",
                "Ktor Client",
                "Coroutines",
                "SQLDelight",
                "Firebase"
            ),
            githubUrl = "https://github.com/mshubhr/FieldSync",
            demoUrl = "https://mshubhr.github.io/FieldSync/",
            isPrivate = false,
            number = "02",
            testCoverage = "Cross-platform KMP Common Tests - 100% Pass",
            architectureDiagramUrl = "https://github.com/mshubhr/FieldSync#architecture",
            screenshots = emptyList()
        ), CoreProjectItem(
            name = "VideoApp",
            date = "Jun 2026",
            subtitle = "Video Streaming App & Go Backend",
            category = "VIDEO / GO BACKEND",
            description = "Video streaming mobile application backed by a Go HTTP service and PostgreSQL storage with ExoPlayer Media3 media buffering.",
            problem = "Video latency and database connection bottlenecks during concurrent video streaming requests.",
            contribution = "Built chunked streaming HTTP endpoints in Go with PostgreSQL connection pooling, query indexing, and ExoPlayer Media3 integration on Android.",
            outcome = "Delivered video metadata API responses and smooth adaptive media playback validated under concurrent request load testing.",
            bullets = listOf(
                "Backend video processing and metadata service engineered in Go (Golang) and PostgreSQL.",
                "Adaptive chunked video streaming endpoints integrated with ExoPlayer Media3 on Android.",
                "Clean database migration scripts, query indexing, and connection pooling."
            ),
            highlights = listOf(
                "Go (Golang) HTTP service with PostgreSQL storage",
                "Adaptive ExoPlayer Media3 video streaming API",
                "Clean database migrations & query connection pooling"
            ),
            tags = listOf("Go", "Gin", "PostgreSQL", "ExoPlayer Media3", "REST APIs", "Kotlin", "Docker"),
            githubUrl = "https://github.com/mshubhr/VideoApp",
            demoUrl = "https://github.com/mshubhr/videoApp-Go",
            isPrivate = false,
            number = "03",
            testCoverage = "Go HTTP Handler & Database Query Unit Tests",
            architectureDiagramUrl = "https://github.com/mshubhr/videoApp-Go/blob/main/docs/architecture.md",
            screenshots = emptyList()
        ), CoreProjectItem(
            name = "Clink",
            date = "Jan 2026",
            subtitle = "Mobile App with FastAPI Backend",
            category = "MOBILE / FASTAPI BACKEND",
            description = "Backend service and mobile client engineered with FastAPI async coroutines and Dart/Flutter state management.",
            problem = "Synchronous Flask backend suffered from request blocking under heavy concurrent user traffic.",
            contribution = "Migrated legacy synchronous WSGI (Flask) backend to asynchronous ASGI (FastAPI) utilizing non-blocking async I/O coroutines, paired with a reactive mobile client.",
            outcome = "Enhanced backend request concurrency and throughput capacity through asynchronous I/O request handling.",
            bullets = listOf(
                "Migrated legacy Python backend from Flask to FastAPI for async I/O concurrency.",
                "Dynamic mobile interface in Dart with reactive state management and cached RESTful HTTP requests.",
                "Structured OpenAPI documentation and robust request validation middleware."
            ),
            highlights = listOf(
                "FastAPI asynchronous backend with Python",
                "Flutter mobile client written in Dart",
                "Asynchronous I/O migration for high-concurrency requests"
            ),
            tags = listOf("Flutter", "Dart", "Python", "FastAPI", "AsyncIO", "REST APIs"),
            githubUrl = "https://github.com/mshubhr",
            isPrivate = true,
            number = "04",
            testCoverage = "FastAPI Async Integration Tests",
            architectureDiagramUrl = "https://github.com/mshubhr",
            screenshots = emptyList()
        )
    )

    override val skillCategories = listOf(
        SkillCategory(
            title = "Modern Android & Jetpack Compose", skills = listOf(
                "Kotlin",
                "Java",
                "Android SDK 35/37",
                "Jetpack Compose M3",
                "Navigation 3",
                "MotionLayout",
                "MVVM & MVI",
                "Room Database",
                "WorkManager",
                "Hilt / DI",
                "Flutter & Dart"
            )
        ), SkillCategory(
            title = "Architecture & Kotlin Multiplatform", skills = listOf(
                "Clean Architecture",
                "Kotlin Multiplatform (KMP)",
                "Compose Multiplatform",
                "Coroutines & Flow",
                "Ktor Client/Server",
                "SQLDelight",
                "Retrofit",
                "RESTful APIs",
                "Offline-First Storage"
            )
        ), SkillCategory(
            title = "Media, AI & Cloud Services", skills = listOf(
                "ExoPlayer Media3",
                "LiteRT & GenAI Agent",
                "AppFunctions API",
                "Agora RTC SDK",
                "Firebase (FCM, Auth, DB)",
                "AWS Rekognition",
                "Google Maps & Places"
            )
        ), SkillCategory(
            title = "Performance, 16KB Page & Tools", skills = listOf(
                "16 KB Page-Size Migration",
                "Android SDK 35/37 Target",
                "R8 / ProGuard Keep Rules",
                "Perfetto & Profiling",
                "JUnit & Espresso",
                "Git & GitLab",
                "Gradle Kotlin DSL",
                "Python & FastAPI"
            )
        )
    )

    override fun observeContact(): Flow<ContactInfo> = flowOf(contact)
    override fun observeEducation(): Flow<EducationItem> = flowOf(education)
    override fun observeExperiences(): Flow<List<ExperienceItem>> = flowOf(experiences)
    override fun observeAchievements(): Flow<List<AchievementItem>> = flowOf(achievements)
    override fun observeProjects(): Flow<List<CoreProjectItem>> = flowOf(projects)
    override fun observeSkillCategories(): Flow<List<SkillCategory>> = flowOf(skillCategories)
}

object PortfolioRepository : PortfolioDataSource by DefaultPortfolioDataSource()
