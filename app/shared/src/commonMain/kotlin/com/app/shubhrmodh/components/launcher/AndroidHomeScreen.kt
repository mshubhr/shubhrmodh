package com.app.shubhrmodh.components.launcher

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.shubhrmodh.assistant.AssistantActionTarget
import com.app.shubhrmodh.components.CustomIcons
import com.app.shubhrmodh.components.assistant.PortfolioAssistantModal
import com.app.shubhrmodh.components.motion.GoldAccentBright
import com.app.shubhrmodh.components.motion.MotionGoldenLightCard
import com.app.shubhrmodh.components.motion.hoverScale
import com.app.shubhrmodh.components.motion.pressScale
import com.app.shubhrmodh.data.PortfolioRepository
import com.app.shubhrmodh.navigation.NavKey
import com.app.shubhrmodh.theme.BorderWhite
import com.app.shubhrmodh.theme.PortfolioTheme
import com.app.shubhrmodh.theme.PureWhite
import com.app.shubhrmodh.theme.White08
import com.app.shubhrmodh.theme.White15
import com.app.shubhrmodh.theme.White50
import com.app.shubhrmodh.theme.White70
import kotlinx.coroutines.launch

@Composable
fun AndroidHomeScreen(
    onNavigate: (NavKey) -> Unit,
    modifier: Modifier = Modifier,
    onBackToPortfolio: () -> Unit = {}
) {
    val contact = PortfolioRepository.contact
    val uriHandler = LocalUriHandler.current
    val scrollState = rememberScrollState()
    val dockScrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()
    var showAiModal by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize().navigationBarsPadding()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xF0070A0F))
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color(0xFF0D3322))
                            .border(1.dp, Color(0xFF00E676), RoundedCornerShape(20.dp))
                            .clickable(role = Role.Button) { showAiModal = true }
                            .padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = CustomIcons.Sparkles,
                            contentDescription = "Open Portfolio Assistant",
                            tint = Color(0xFF00E676),
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "Ask Assistant ✨",
                            color = Color(0xFF00E676),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color(0xFF1E293B))
                            .border(1.dp, Color(0xFF3B82F6), RoundedCornerShape(20.dp))
                            .clickable(role = Role.Button, onClick = onBackToPortfolio)
                            .padding(horizontal = 14.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = CustomIcons.ArrowBack,
                            contentDescription = "Exit to Portfolio Website",
                            tint = Color(0xFF3B82F6),
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "Exit Simulator",
                            color = Color(0xFFF8FAFC),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color(0xFF00E676))
                    )
                    Text(
                        text = "ANDROID 15",
                        color = Color(0xFF94A3B8),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(scrollState),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp, bottom = 20.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = contact.name,
                            color = PureWhite,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "2+ Yrs Exp • ${contact.title}",
                        color = White50,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color(0xFF0F172A))
                        .border(1.dp, Color(0xFF334155), RoundedCornerShape(24.dp))
                        .clickable(role = Role.Button) { onNavigate(NavKey.Projects) }
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = CustomIcons.Search,
                        contentDescription = "Search",
                        tint = Color(0xFF00E676),
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Search projects, skills & tech stack...",
                        color = White50,
                        fontSize = 13.sp,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                MotionGoldenLightCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(role = Role.Button) { onNavigate(NavKey.Achievements) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0x33D4AF37))
                                    .border(1.dp, Color(0xFFD4AF37), RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = CustomIcons.Trophy,
                                    contentDescription = null,
                                    tint = GoldAccentBright,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = "MOTION GOLDEN LIGHT",
                                    color = GoldAccentBright,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.2.sp
                                )
                                Text(
                                    text = "Tilt phone to interact with sheen",
                                    color = PureWhite,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        Icon(
                            imageVector = CustomIcons.ArrowRight,
                            contentDescription = "View Honors",
                            tint = GoldAccentBright,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                val appList = remember(contact) {
                    listOf(
                        LauncherAppItem("Assistant", CustomIcons.Sparkles) { showAiModal = true },
                        LauncherAppItem("AI Solver", CustomIcons.Brain) { onNavigate(NavKey.ProblemSolver) },
                        LauncherAppItem("Messages", CustomIcons.Chat) { onNavigate(NavKey.Chat) },
                        LauncherAppItem("Exit Web", CustomIcons.ArrowBack, onBackToPortfolio),
                        LauncherAppItem("About", CustomIcons.School) { onNavigate(NavKey.About) },
                        LauncherAppItem("Experience", CustomIcons.Work) { onNavigate(NavKey.Experience) },
                        LauncherAppItem("Projects", CustomIcons.Code) { onNavigate(NavKey.Projects) },
                        LauncherAppItem("Skills", CustomIcons.Sparkles) { onNavigate(NavKey.Skills) },
                        LauncherAppItem("Honors", CustomIcons.Trophy) { onNavigate(NavKey.Achievements) },
                        LauncherAppItem("Dialer", CustomIcons.Phone) { onNavigate(NavKey.Contact) },
                        LauncherAppItem("GitHub", CustomIcons.GitHub) { uriHandler.openUri(contact.githubUrl) },
                        LauncherAppItem("LinkedIn", CustomIcons.LinkedIn) { uriHandler.openUri(contact.linkedinUrl) },
                        LauncherAppItem("Email", CustomIcons.Mail) { uriHandler.openUri("mailto:${contact.email}") }
                    )
                }

                appList.chunked(4).forEach { rowApps ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        rowApps.forEach { app ->
                            AndroidAppIcon(app = app)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(32.dp))
                    .background(White08)
                    .border(1.dp, BorderWhite, RoundedCornerShape(32.dp))
                    .horizontalScroll(dockScrollState)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                DockItem(
                    icon = CustomIcons.ArrowBack,
                    label = "Exit to Web",
                    isSelected = true,
                    onClick = onBackToPortfolio
                )

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(24.dp)
                        .background(BorderWhite)
                )

                DockItem(
                    icon = CustomIcons.Sparkles,
                    label = "Home",
                    onClick = { onNavigate(NavKey.Home) }
                )
                DockItem(
                    icon = CustomIcons.Code,
                    label = "Projects",
                    onClick = { onNavigate(NavKey.Projects) }
                )
                DockItem(
                    icon = CustomIcons.Mail,
                    label = "Email",
                    onClick = { uriHandler.openUri("mailto:${contact.email}") }
                )
                DockItem(
                    icon = CustomIcons.LinkedIn,
                    label = "LinkedIn",
                    onClick = { uriHandler.openUri(contact.linkedinUrl) }
                )
                DockItem(
                    icon = CustomIcons.GitHub,
                    label = "GitHub",
                    onClick = { uriHandler.openUri(contact.githubUrl) }
                )

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(24.dp)
                        .background(BorderWhite)
                )

                DockTopButton {
                    coroutineScope.launch {
                        scrollState.animateScrollTo(0)
                    }
                }
            }
        }
        if (showAiModal) {
            PortfolioAssistantModal(
                onActionSelected = { target ->
                    when (target) {
                        AssistantActionTarget.Projects -> onNavigate(NavKey.Projects)
                        AssistantActionTarget.Experience -> onNavigate(NavKey.Experience)
                        AssistantActionTarget.Skills -> onNavigate(NavKey.Skills)
                        AssistantActionTarget.Contact -> onNavigate(NavKey.Contact)
                    }
                },
                onDismiss = { showAiModal = false }
            )
        }
    }
}

@Composable
fun DockItem(
    icon: ImageVector,
    label: String,
    isSelected: Boolean = false,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    val showText = isHovered || isSelected

    Row(
        modifier = Modifier
            .height(42.dp)
            .graphicsLayer {
                val scale = if (isHovered) 1.08f else 1f
                scaleX = scale
                scaleY = scale
            }
            .clip(RoundedCornerShape(21.dp))
            .background(if (showText) White15 else Color.Transparent)
            .border(
                width = if (showText) 1.dp else 0.dp,
                color = if (showText) BorderWhite else Color.Transparent,
                shape = RoundedCornerShape(21.dp)
            )
            .clickable(
                role = Role.Button,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = if (showText) 14.dp else 0.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier.size(42.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = PureWhite,
                modifier = Modifier.size(20.dp)
            )
        }

        AnimatedVisibility(visible = showText) {
            Text(
                text = label,
                color = PureWhite,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1
            )
        }
    }
}

@Composable
fun DockTopButton(
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    Row(
        modifier = Modifier
            .height(42.dp)
            .graphicsLayer {
                val scale = if (isHovered) 1.10f else 1f
                scaleX = scale
                scaleY = scale
            }
            .clip(RoundedCornerShape(21.dp))
            .background(if (isHovered) White15 else Color.Transparent)
            .clickable(
                role = Role.Button,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Icon(
            imageVector = CustomIcons.ArrowUp,
            contentDescription = "Scroll to top",
            tint = PureWhite,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = "Top",
            color = PureWhite,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

data class LauncherAppItem(
    val name: String, val icon: ImageVector, val onClick: () -> Unit
)

@Composable
fun AndroidAppIcon(app: LauncherAppItem) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(72.dp)
            .hoverScale(isHovered, scale = 1.08f)
            .pressScale(interactionSource)
            .clickable(
                role = Role.Button,
                interactionSource = interactionSource,
                indication = null,
                onClick = app.onClick
            )
            .padding(vertical = 4.dp)
            .semantics { contentDescription = "Open ${app.name}" }
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(if (isHovered) Color(0xFF1E293B) else Color(0xFF0F172A))
                .border(
                    1.dp,
                    if (isHovered) Color(0xFF00E676) else Color(0xFF334155),
                    RoundedCornerShape(18.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = app.icon,
                contentDescription = null,
                tint = if (isHovered) Color(0xFF00E676) else PureWhite,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = app.name,
            color = if (isHovered) PureWhite else White70,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
    }
}

@Preview
@Composable
private fun AndroidHomeScreenPreview() {
    PortfolioTheme {
        AndroidHomeScreen(
            onNavigate = {},
            onBackToPortfolio = {}
        )
    }
}
