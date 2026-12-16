package app.askday.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import app.askday.R

/** The two color sets, matching the design. */
data class AskColors(
    val dark: Boolean,
    val bg: Color,
    val glow: Color,
    val ink: Color,
    val ink2: Color,
    val muted: Color,
    val muted3: Color,
    val surface: Color,
    val line: Color,
    val line2: Color,
    val chip: Color,
    val dash: Color,
    val iconBtn: Color,
    val iconBtnLine: Color,
    val btnBg: Color,
    val btnFg: Color,
    val bar: Color,
    val inputBg: Color,
    val link: Color,
    val likedBg: Color,
    val likedInk: Color,
    val flameBg: Color,
    val flameLine: Color,
    val flameInk: Color,
    val iceBg: Color,
    val iceLine: Color,
    val iceInk: Color,
    val riskBg: Color,
    val riskLine: Color,
    val riskInk: Color,
    val okBg: Color,
    val okInk: Color,
    val goldBg: Color,
    val goldInk: Color,
    val goldLine: Color,
    val danger: Color,
    val overlay: Color,
    val streakCard: List<Color>,
)

val LightColors = AskColors(
    dark = false,
    bg = Color(0xFFF3F5F4), glow = Color(0xFFE4DDFB), ink = Color(0xFF0B1211), ink2 = Color(0xFF1F2A28),
    muted = Color(0xFF55655F), muted3 = Color(0xFF62716B), surface = Color.White, line = Color(0xFFE6EBE9),
    line2 = Color(0xFFD5DDDA), chip = Color(0xFFEEF2F1), dash = Color(0xFFA9B7B3), iconBtn = Color.White,
    iconBtnLine = Color(0xFFE6EBE9), btnBg = Color(0xFF0B1211), btnFg = Color.White, bar = Color(0xF7FFFFFF),
    inputBg = Color.White, link = Color(0xFF05775F), likedBg = Color(0xFFD9FBEF), likedInk = Color(0xFF05775F),
    flameBg = Color(0xFFFFEDE3), flameLine = Color(0xFFFFD0B5), flameInk = Color(0xFFC2410C),
    iceBg = Color(0xFFEAF3FF), iceLine = Color(0xFFC4DEFF), iceInk = Color(0xFF1D6FD1),
    riskBg = Color(0xFFFFEFEC), riskLine = Color(0xFFFFCFC7), riskInk = Color(0xFFB4261A),
    okBg = Color(0xFFD9FBEF), okInk = Color(0xFF05775F), goldBg = Color(0xFFFFF7CC), goldInk = Color(0xFF8A5A00),
    goldLine = Color(0xFFF5D94A), danger = Color(0xFFB42318), overlay = Color(0x8C0B1211),
    streakCard = listOf(Color(0xFFFFEDE3), Color(0xFFFFE6F0)),
)

val DarkColors = AskColors(
    dark = true,
    bg = Color(0xFF08100F), glow = Color(0xFF1E1838), ink = Color(0xFFF3F8F6), ink2 = Color(0xFFD6E2DF),
    muted = Color(0xFF8FA19C), muted3 = Color(0xFF7D8F8A), surface = Color(0xFF121A19), line = Color(0xFF1F2A28),
    line2 = Color(0xFF2C3A37), chip = Color(0xFF1A2423), dash = Color(0xFF4A5C58), iconBtn = Color(0x0FFFFFFF),
    iconBtnLine = Color(0x14FFFFFF), btnBg = Color(0xFFF3F8F6), btnFg = Color(0xFF08100F), bar = Color(0xF5121A19),
    inputBg = Color(0xFF121A19), link = Color(0xFF5CF0C8), likedBg = Color(0xFF0F3B33), likedInk = Color(0xFF7FF5D6),
    flameBg = Color(0x24FF8551), flameLine = Color(0x59FF8551), flameInk = Color(0xFFFFB085),
    iceBg = Color(0x1F7CC4FF), iceLine = Color(0x597CC4FF), iceInk = Color(0xFF9BD2FF),
    riskBg = Color(0x1FFF6B5B), riskLine = Color(0x59FF6B5B), riskInk = Color(0xFFFF9C90),
    okBg = Color(0x245CF0C8), okInk = Color(0xFF7FF5D6), goldBg = Color(0x24FDE047), goldInk = Color(0xFFFDE047),
    goldLine = Color(0x59FDE047), danger = Color(0xFFFF8A80), overlay = Color(0x99000000),
    streakCard = listOf(Color(0x38FF8551), Color(0x29FF5E8A)),
)

val LocalColors = compositionLocalOf { LightColors }

/** Colors that look the same in both themes. */
object Brand {
    // Mint leads; violet, coral and lemon are the play colors.
    val mint = Color(0xFF5CF0C8)
    val accent = Color(0xFF0BA57F) // mint deep enough for icons, borders and big numbers on white
    val violet = Color(0xFFA78BFA)
    val pink = Color(0xFFFF5E8A)
    val blue = Color(0xFF7CC4FF)
    val lemon = Color(0xFFFDE047)
    val coral = Color(0xFFFF8551)
    val sun = Brush.linearGradient(listOf(Color(0xFFFDE047), Color(0xFFFFB86B)))
    val flame = Color(0xFFFF8551)
    val ok = Color(0xFF22C997)
    /** Text and icons on mint, lemon, coral and violet. */
    val onHero = Color(0xFF03140F)
    val onHeroMuted = Color(0xC703140F)
    val hero = Brush.linearGradient(listOf(Color(0xFF5CF0C8), Color(0xFF7DF5D4)), start = Offset(0f, 0f), end = Offset(900f, 900f))
    val avatar = listOf(0xFFFFC2A0, 0xFFA8DDFF, 0xFFCBBEFF, 0xFFFFE883, 0xFF9DF3DA, 0xFFFFB3CC).map { Color(it) }
    val avatarInk = Color(0xFF03140F)
}

/** Bundled variable fonts: Bricolage Grotesque for headlines, DM Sans for everything else. */
@OptIn(androidx.compose.ui.text.ExperimentalTextApi::class)
object AskFonts {
    val display = FontFamily(
        Font(R.font.bricolage, FontWeight.ExtraBold, variationSettings = FontVariation.Settings(FontVariation.weight(800))),
    )
    val body = FontFamily(
        Font(R.font.dmsans, FontWeight.Normal, variationSettings = FontVariation.Settings(FontVariation.weight(400))),
        Font(R.font.dmsans, FontWeight.Medium, variationSettings = FontVariation.Settings(FontVariation.weight(500))),
        Font(R.font.dmsans, FontWeight.Bold, variationSettings = FontVariation.Settings(FontVariation.weight(700))),
    )
}

val colors: AskColors
    @Composable get() = LocalColors.current
