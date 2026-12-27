package com.app.shubhrmodh.data

import com.app.shubhrmodh.core.CoreProjectItem
import com.app.shubhrmodh.core.PortfolioRepository as CoreRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.jetbrains.compose.resources.DrawableResource

import shubhrmodh.app.shared.generated.resources.Res
import shubhrmodh.app.shared.generated.resources.fieldsync_logo
import shubhrmodh.app.shared.generated.resources.fieldsync_screenshot
import shubhrmodh.app.shared.generated.resources.fs_dashboard
import shubhrmodh.app.shared.generated.resources.fs_dashboard_desktop
import shubhrmodh.app.shared.generated.resources.fs_onboarding
import shubhrmodh.app.shared.generated.resources.fs_profile
import shubhrmodh.app.shared.generated.resources.fs_signin
import shubhrmodh.app.shared.generated.resources.fs_signup
import shubhrmodh.app.shared.generated.resources.fs_sync_lab
import shubhrmodh.app.shared.generated.resources.shopflow_cart
import shubhrmodh.app.shared.generated.resources.shopflow_catalog
import shubhrmodh.app.shared.generated.resources.shopflow_details
import shubhrmodh.app.shared.generated.resources.videoapp_logo
import shubhrmodh.app.shared.generated.resources.videoapp_thumb1
import shubhrmodh.app.shared.generated.resources.videoapp_thumb2
import shubhrmodh.app.shared.generated.resources.videoapp_thumb3

typealias ContactInfo = com.app.shubhrmodh.core.ContactInfo
typealias ExperienceItem = com.app.shubhrmodh.core.ExperienceItem
typealias SkillCategory = com.app.shubhrmodh.core.SkillCategory
typealias AchievementItem = com.app.shubhrmodh.core.AchievementItem
typealias EducationItem = com.app.shubhrmodh.core.EducationItem

data class ProjectItem(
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
    val screenshotUrls: List<String> = emptyList(),
    val screenshots: List<DrawableResource> = emptyList()
) {
    companion object {
        fun fromCore(
            core: CoreProjectItem, screenshots: List<DrawableResource> = emptyList()
        ): ProjectItem {
            return ProjectItem(
                name = core.name,
                date = core.date,
                subtitle = core.subtitle,
                category = core.category,
                description = core.description,
                problem = core.problem,
                contribution = core.contribution,
                outcome = core.outcome,
                bullets = core.bullets,
                highlights = core.highlights,
                tags = core.tags,
                githubUrl = core.githubUrl,
                demoUrl = core.demoUrl,
                isPrivate = core.isPrivate,
                number = core.number,
                testCoverage = core.testCoverage,
                architectureDiagramUrl = core.architectureDiagramUrl,
                screenshotUrls = core.screenshots,
                screenshots = screenshots
            )
        }
    }
}

object PortfolioRepository {
    val contact: ContactInfo get() = CoreRepository.contact
    val education: EducationItem get() = CoreRepository.education
    val experiences: List<ExperienceItem> get() = CoreRepository.experiences
    val achievements: List<AchievementItem> get() = CoreRepository.achievements
    val skillCategories: List<SkillCategory> get() = CoreRepository.skillCategories

    private fun getScreenshotsForProject(projectName: String): List<DrawableResource> {
        return when (projectName) {
            "ShopFlow" -> listOf(
                Res.drawable.shopflow_catalog,
                Res.drawable.shopflow_details,
                Res.drawable.shopflow_cart
            )
            "FieldSync" -> listOf(
                Res.drawable.fs_onboarding,
                Res.drawable.fs_dashboard,
                Res.drawable.fs_profile,
            )
            "VideoApp" -> listOf(
                Res.drawable.videoapp_thumb1,
                Res.drawable.videoapp_thumb2,
                Res.drawable.videoapp_thumb3,
                Res.drawable.videoapp_logo
            )
            else -> emptyList()
        }
    }

    val projects: List<ProjectItem> = CoreRepository.projects.map {
        ProjectItem.fromCore(it, screenshots = getScreenshotsForProject(it.name))
    }

    fun observeContact(): Flow<ContactInfo> = CoreRepository.observeContact()
    fun observeExperiences(): Flow<List<ExperienceItem>> = CoreRepository.observeExperiences()
    fun observeProjects(): Flow<List<ProjectItem>> =
        CoreRepository.observeProjects().map { coreList ->
            coreList.map {
                ProjectItem.fromCore(it, screenshots = getScreenshotsForProject(it.name))
            }
        }
}
