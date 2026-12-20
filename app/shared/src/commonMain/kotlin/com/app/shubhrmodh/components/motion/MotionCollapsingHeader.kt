package com.app.shubhrmodh.components.motion

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.shubhrmodh.components.CustomIcons
import com.app.shubhrmodh.theme.AndroidBorderDark
import com.app.shubhrmodh.theme.AndroidGreenAccent
import com.app.shubhrmodh.theme.AndroidGreenDarkContainer
import com.app.shubhrmodh.theme.AndroidSoftGrey
import com.app.shubhrmodh.theme.AndroidTextWhite
import com.app.shubhrmodh.theme.BorderWhite
import com.app.shubhrmodh.theme.BorderWhiteBold

@Composable
fun MotionCollapsingHeader(
    title: String,
    subtitle: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    scrollOffset: Int = 0,
    scrollOffsetProvider: (() -> Int)? = null,
    maxScrollOffset: Float = 140f,
    onBack: (() -> Unit)? = null,
    onActionClick: (() -> Unit)? = null,
    actionIcon: ImageVector? = null,
) {
    val currentScrollOffset = scrollOffsetProvider?.invoke() ?: scrollOffset
    val rawProgress = (currentScrollOffset / maxScrollOffset).coerceIn(0f, 1f)
    val progress by animateFloatAsState(targetValue = rawProgress, label = "MotionProgress")

    val headerHeight = (120 - (progress * 56)).dp
    val titleFontSize = (24 - (progress * 7)).sp
    val subtitleAlpha = (1f - (progress * 1.5f)).coerceIn(0f, 1f)
    val iconSize = (42 - (progress * 14)).dp

    Box(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(headerHeight)
            .background(Color(0xF5070A0F))
            .border(
                width = 1.dp,
                color = if (progress > 0.2f) BorderWhiteBold else AndroidBorderDark,
                shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp),
            )
            .padding(horizontal = 20.dp, vertical = 10.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (onBack != null) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF1E293B))
                        .border(1.dp, BorderWhite, CircleShape),
                ) {
                    Icon(
                        imageVector = CustomIcons.ArrowBack,
                        contentDescription = "Navigate Back",
                        tint = AndroidTextWhite,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
            }

            Box(
                modifier = Modifier
                    .size(iconSize)
                    .clip(RoundedCornerShape(12.dp))
                    .background(AndroidGreenDarkContainer)
                    .border(1.dp, AndroidGreenAccent, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = AndroidGreenAccent,
                    modifier = Modifier.size(iconSize * 0.52f),
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = AndroidTextWhite,
                    fontSize = titleFontSize,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                )

                if (subtitleAlpha > 0.05f) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        color = AndroidSoftGrey,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.alpha(subtitleAlpha),
                        maxLines = 1,
                    )
                }
            }

            if ((actionIcon != null) && (onActionClick != null)) {
                IconButton(
                    onClick = onActionClick,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF1E293B))
                        .border(1.dp, BorderWhite, CircleShape),
                ) {
                    Icon(
                        imageVector = actionIcon,
                        contentDescription = "Action",
                        tint = AndroidTextWhite,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
    }
}
