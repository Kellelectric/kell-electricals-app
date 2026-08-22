package com.kellelectricals.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kellelectricals.app.ui.theme.KellAccent
import com.kellelectricals.app.ui.theme.KellAccentTagBg
import com.kellelectricals.app.ui.theme.KellAccentTagFg
import com.kellelectricals.app.ui.theme.KellBg
import com.kellelectricals.app.ui.theme.KellDivider
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

/** Full-bleed screen ground, matching .kell-screen. */
@Composable
fun KellScreen(
    modifier: Modifier = Modifier,
    scrollable: Boolean = false,
    horizontalPadding: Dp = 26.dp,
    verticalPadding: Dp = 36.dp,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(KellBg)
            .then(if (scrollable) Modifier.verticalScroll(rememberScrollState()) else Modifier)
            .padding(horizontal = horizontalPadding, vertical = verticalPadding),
        horizontalAlignment = horizontalAlignment,
        content = content,
    )
}

@Composable
fun KellEyebrow(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text.uppercase(),
        style = KellType.eyebrow,
        color = KellText.copy(alpha = 0.55f),
        modifier = modifier,
    )
}

@Composable
fun KellCorner(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text.uppercase(),
        style = KellType.corner,
        color = KellText.copy(alpha = 0.45f),
        modifier = modifier,
    )
}

/** Dispatch-style handwritten-feel marginal annotation. */
@Composable
fun KellNote(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = KellType.note,
        color = KellAccent,
        modifier = modifier.graphicsLayer { rotationZ = -1.2f },
    )
}

enum class KellButtonVariant { Primary, Secondary, Ghost }

@Composable
fun KellButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: KellButtonVariant = KellButtonVariant.Primary,
    fillMaxWidth: Boolean = false,
) {
    val (borderColor, textColor) = when (variant) {
        KellButtonVariant.Primary -> KellAccent to KellAccent
        KellButtonVariant.Secondary -> KellDivider to KellText
        KellButtonVariant.Ghost -> Color.Transparent to KellAccent
    }
    val horizontalPadding = if (variant == KellButtonVariant.Ghost) 5.dp else 17.dp
    Box(
        modifier = modifier
            .then(if (fillMaxWidth) Modifier.fillMaxWidth() else Modifier)
            .clip(RoundedCornerShape(4.dp))
            .then(
                if (variant != KellButtonVariant.Ghost) {
                    Modifier.border(1.dp, borderColor, RoundedCornerShape(4.dp))
                } else Modifier
            )
            .clickable(onClick = onClick)
            .padding(horizontal = horizontalPadding, vertical = 9.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(text, style = KellType.button, color = textColor)
    }
}

@Composable
fun KellCard(
    modifier: Modifier = Modifier,
    borderColor: Color = KellDivider,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, borderColor, RoundedCornerShape(4.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(9.dp),
        content = content,
    )
}

@Composable
fun KellRowCard(
    modifier: Modifier = Modifier,
    borderColor: Color = KellDivider,
    content: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, borderColor, RoundedCornerShape(4.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        content = content,
    )
}

@Composable
fun KellCardKicker(text: String, modifier: Modifier = Modifier) {
    Text(text.uppercase(), style = KellType.cardKicker, color = KellAccent, modifier = modifier)
}

enum class KellTagVariant { Outline, Accent }

@Composable
fun KellTag(text: String, variant: KellTagVariant = KellTagVariant.Outline, modifier: Modifier = Modifier) {
    val bg = if (variant == KellTagVariant.Accent) KellAccentTagBg else Color.Transparent
    val fg = if (variant == KellTagVariant.Accent) KellAccentTagFg else KellAccent
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(3.dp))
            .background(bg)
            .then(
                if (variant == KellTagVariant.Outline) Modifier.border(1.dp, KellAccent, RoundedCornerShape(3.dp))
                else Modifier
            )
            .padding(horizontal = 10.dp, vertical = 3.dp),
    ) {
        Text(text, style = KellType.tag, color = fg)
    }
}

@Composable
fun KellRoleCard(
    initial: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(4.dp))
            .border(1.dp, KellDivider, RoundedCornerShape(4.dp))
            .clickable(onClick = onClick)
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        KellIconBadge(initial, size = 44.dp)
        Column {
            Text(title, style = KellType.cardTitleLg, color = KellText)
            Text(subtitle, style = KellType.bodyTiny, color = KellText.copy(alpha = 0.6f))
        }
    }
}

/** The circular initials badge used for role cards and service list rows. */
@Composable
fun KellIconBadge(text: String, size: Dp = 44.dp, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(size)
            .border(1.dp, KellAccent, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        val style = if (size >= 40.dp) {
            KellType.h5.copy(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
        } else {
            KellType.tag
        }
        Text(text, style = style, color = KellAccent)
    }
}

@Composable
fun KellAvatarPlaceholder(size: Dp, modifier: Modifier = Modifier, borderColor: Color = KellDivider) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .border(1.dp, borderColor, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            "Photo",
            style = KellType.bodyTiny.copy(fontSize = 9.sp),
            color = KellText.copy(alpha = 0.45f),
        )
    }
}

@Composable
fun KellOtpBox(digit: String, active: Boolean, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(width = 42.dp, height = 52.dp)
            .border(1.dp, if (active) KellAccent else KellDivider, RoundedCornerShape(4.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Text(digit, style = KellType.h3, color = KellText)
    }
}

@Composable
fun KellSegOption(text: String, selected: Boolean, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .border(1.dp, if (selected) KellAccent else KellDivider, RoundedCornerShape(4.dp))
            .padding(vertical = 7.dp, horizontal = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(text, style = KellType.bodySmall, color = if (selected) KellAccent else KellText)
    }
}

@Composable
fun KellDividerLine(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(KellDivider),
    )
}

@Composable
fun KellTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    singleLine: Boolean = true,
    minLines: Int = 1,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val focused by interactionSource.collectIsFocusedAsState()
    Column(modifier = modifier.fillMaxWidth()) {
        Text(label, style = KellType.label, color = KellText.copy(alpha = 0.7f))
        Box(modifier = Modifier.padding(top = 5.dp)) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = if (focused) KellAccent else KellDivider,
                        shape = RoundedCornerShape(4.dp),
                    )
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                textStyle = KellType.input.copy(color = KellText),
                cursorBrush = androidx.compose.ui.graphics.SolidColor(KellAccent),
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = keyboardType),
                visualTransformation = visualTransformation,
                singleLine = singleLine,
                minLines = minLines,
                interactionSource = interactionSource,
                decorationBox = { inner ->
                    Box {
                        if (value.isEmpty() && placeholder.isNotEmpty()) {
                            Text(placeholder, style = KellType.input, color = KellText.copy(alpha = 0.35f))
                        }
                        inner()
                    }
                },
            )
        }
    }
}
