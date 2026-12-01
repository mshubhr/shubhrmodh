package com.app.shubhrmodh.components.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.shubhrmodh.components.CustomIcons
import com.app.shubhrmodh.components.motion.MotionCollapsingHeader
import com.app.shubhrmodh.data.PortfolioRepository
import com.app.shubhrmodh.theme.AndroidCardDark
import com.app.shubhrmodh.theme.AndroidDarkBg
import com.app.shubhrmodh.theme.AndroidGreenAccent
import com.app.shubhrmodh.theme.AndroidGreenDarkContainer
import com.app.shubhrmodh.theme.AndroidSoftGrey
import com.app.shubhrmodh.theme.AndroidTextWhite
import com.app.shubhrmodh.theme.BorderWhiteBold

@Composable
fun ContactScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val (name, _, _, phone, email, linkedinUrl, githubUrl, location) = PortfolioRepository.contact
    val uriHandler = LocalUriHandler.current
    val scrollState = rememberScrollState()

    var dialedNumber by remember { mutableStateOf(phone) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AndroidDarkBg),
    ) {
        MotionCollapsingHeader(
            title = "Phone & Dialer",
            subtitle = "Call, Email & Network Connections",
            icon = CustomIcons.Phone,
            scrollOffsetProvider = { scrollState.value },
            onBack = onBack,
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(AndroidCardDark)
                    .border(1.dp, BorderWhiteBold, RoundedCornerShape(20.dp))
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "DIALER",
                    color = AndroidGreenAccent,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = dialedNumber,
                    color = AndroidTextWhite,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily.Monospace,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = name,
                    color = AndroidSoftGrey,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                )

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = {
                        try {
                            uriHandler.openUri("tel:${dialedNumber.replace(" ", "")}")
                        } catch (_: Exception) {
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AndroidGreenAccent,
                        contentColor = Color(0xFF070A0F),
                    ),
                    shape = RoundedCornerShape(24.dp),
                    contentPadding = PaddingValues(horizontal = 28.dp, vertical = 12.dp),
                ) {
                    Icon(
                        imageVector = CustomIcons.Phone,
                        contentDescription = "Call",
                        tint = Color(0xFF070A0F),
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Call Now", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }

            val contactCards = listOf(
                Triple("Email", email, CustomIcons.Mail to "mailto:$email"),
                Triple("LinkedIn", "shubhr-modh-05b232222", CustomIcons.LinkedIn to linkedinUrl),
                Triple("GitHub", "github.com/mshubhr", CustomIcons.GitHub to githubUrl),
                Triple("Location", location, CustomIcons.Location to null),
            )

            contactCards.forEach { (label, value, action) ->
                val (icon, uri) = action
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(AndroidCardDark)
                        .border(1.dp, BorderWhiteBold, RoundedCornerShape(16.dp))
                        .clickable(enabled = uri != null) {
                            uri?.let { uriHandler.openUri(it) }
                        }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(AndroidGreenDarkContainer)
                            .border(1.dp, AndroidGreenAccent, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = AndroidGreenAccent,
                            modifier = Modifier.size(18.dp),
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = label,
                            color = AndroidSoftGrey,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = value,
                            color = AndroidTextWhite,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }

                    if (uri != null) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFF1E293B))
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                        ) {
                            Text(
                                text = "OPEN",
                                color = AndroidGreenAccent,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                            )
                            Icon(
                                imageVector = CustomIcons.ArrowUpRight,
                                contentDescription = null,
                                tint = AndroidGreenAccent,
                                modifier = Modifier.size(12.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}
