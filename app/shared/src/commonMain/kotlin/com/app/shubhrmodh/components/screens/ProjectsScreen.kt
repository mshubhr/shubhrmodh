package com.app.shubhrmodh.components.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import com.app.shubhrmodh.components.CustomIcons
import com.app.shubhrmodh.components.motion.MotionCollapsingHeader
import com.app.shubhrmodh.data.PortfolioRepository
import com.app.shubhrmodh.data.ProjectItem
import com.app.shubhrmodh.theme.AndroidCardDark
import com.app.shubhrmodh.theme.AndroidDarkBg
import com.app.shubhrmodh.theme.AndroidGreenAccent
import com.app.shubhrmodh.theme.AndroidGreenDarkContainer
import com.app.shubhrmodh.theme.AndroidSoftGrey
import com.app.shubhrmodh.theme.AndroidTextWhite
import com.app.shubhrmodh.theme.BorderWhiteBold

@Composable
fun ProjectsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    initialProject: ProjectItem? = null,
) {
    val projects = PortfolioRepository.projects
    var selectedProject by remember { mutableStateOf(initialProject ?: projects.first()) }
    val scrollState = rememberScrollState()
    val uriHandler = LocalUriHandler.current

    BoxWithConstraints(
        modifier = modifier.fillMaxSize().background(AndroidDarkBg),
    ) {
        val isWide = maxWidth >= 680.dp

        Column(modifier = Modifier.fillMaxSize()) {
            MotionCollapsingHeader(
                title = "Projects",
                subtitle = "Production Android, KMP, ExoPlayer & Systems",
                icon = CustomIcons.Code,
                scrollOffsetProvider = { scrollState.value },
                onBack = onBack,
            )

            if (isWide) {
                Row(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Column(
                        modifier = Modifier.weight(0.42f).fillMaxHeight()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "FEATURED REPOSITORIES",
                            color = AndroidGreenAccent,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        projects.forEach { project ->
                            val isSelected = project.name == selectedProject.name
                            Row(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
                                    .background(if (isSelected) AndroidGreenDarkContainer else AndroidCardDark).border(
                                        1.dp,
                                        if (isSelected) AndroidGreenAccent else BorderWhiteBold,
                                        RoundedCornerShape(14.dp)
                                    ).clickable { selectedProject = project }.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = project.name,
                                        color = if (isSelected) AndroidGreenAccent else AndroidTextWhite,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = project.subtitle,
                                        color = AndroidSoftGrey,
                                        fontSize = 11.sp,
                                        maxLines = 1
                                    )
                                }
                                Text(
                                    text = project.date,
                                    color = if (isSelected) AndroidGreenAccent else AndroidSoftGrey,
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    AnimatedContent(
                        targetState = selectedProject,
                        modifier = Modifier.weight(0.58f).fillMaxHeight(),
                        label = "ProjectDetailScene"
                    ) { project ->
                        ProjectDetailCard(
                            project = project,
                            onOpenGitHub = { uriHandler.openUri(project.githubUrl) },
                            onOpenDemo = if (!project.demoUrl.isNullOrBlank()) { { uriHandler.openUri(project.demoUrl) } } else null,
                            onOpenArchitecture = if (!project.architectureDiagramUrl.isNullOrBlank()) { { uriHandler.openUri(project.architectureDiagramUrl) } } else null,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxSize().verticalScroll(scrollState)
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    projects.forEach { project ->
                        ProjectDetailCard(
                            project = project,
                            onOpenGitHub = { uriHandler.openUri(project.githubUrl) },
                            onOpenDemo = if (!project.demoUrl.isNullOrBlank()) { { uriHandler.openUri(project.demoUrl) } } else null,
                            onOpenArchitecture = if (!project.architectureDiagramUrl.isNullOrBlank()) { { uriHandler.openUri(project.architectureDiagramUrl) } } else null,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProjectDetailCard(
    project: ProjectItem,
    onOpenGitHub: () -> Unit,
    modifier: Modifier = Modifier,
    onOpenDemo: (() -> Unit)? = null,
    onOpenArchitecture: (() -> Unit)? = null
) {
    Card(
        modifier = modifier.border(1.dp, BorderWhiteBold, RoundedCornerShape(20.dp)),
        colors = CardDefaults.cardColors(containerColor = AndroidCardDark),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp).verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = project.name,
                        color = AndroidTextWhite,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = project.subtitle, color = AndroidSoftGrey, fontSize = 12.sp, fontWeight = FontWeight.Medium
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF1E293B))
                        .border(1.dp, BorderWhiteBold, RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = project.date,
                        color = AndroidGreenAccent,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "TECHNICAL HIGHLIGHTS",
                color = AndroidGreenAccent,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(8.dp))

            project.bullets.forEach { bullet ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "⚡",
                        color = AndroidGreenAccent,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(end = 8.dp, top = 2.dp)
                    )
                    Text(
                        text = bullet, color = AndroidTextWhite, fontSize = 13.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                project.tags.forEach { tag ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0xFF1E293B))
                            .border(1.dp, BorderWhiteBold, RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = tag,
                            color = AndroidSoftGrey,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            if (project.screenshots.isNotEmpty()) {
                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = "SCREENSHOTS",
                    color = AndroidGreenAccent,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
                ) {
                    project.screenshots.forEachIndexed { index, res ->
                        Image(
                            painter = painterResource(res),
                            contentDescription = "${project.name} Screenshot ${index + 1}",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .height(220.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .border(1.dp, BorderWhiteBold, RoundedCornerShape(10.dp))
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (onOpenDemo != null) {
                Button(
                    onClick = onOpenDemo,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1E293B),
                        contentColor = AndroidGreenAccent
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, BorderWhiteBold, RoundedCornerShape(12.dp))
                ) {
                    Icon(
                        imageVector = CustomIcons.Play,
                        contentDescription = null,
                        tint = AndroidGreenAccent,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Watch Demo Video",
                        color = AndroidGreenAccent,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
            }

            if (onOpenArchitecture != null) {
                Button(
                    onClick = onOpenArchitecture,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1E293B),
                        contentColor = AndroidTextWhite
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, BorderWhiteBold, RoundedCornerShape(12.dp))
                ) {
                    Icon(
                        imageVector = CustomIcons.Code,
                        contentDescription = null,
                        tint = AndroidGreenAccent,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "View Architecture Documentation",
                        color = AndroidTextWhite,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
            }

            Button(
                onClick = onOpenGitHub, colors = ButtonDefaults.buttonColors(
                    containerColor = AndroidGreenAccent, contentColor = Color(0xFF070A0F)
                ), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = CustomIcons.GitHub,
                    contentDescription = null,
                    tint = Color(0xFF070A0F),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "View Repository on GitHub",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
