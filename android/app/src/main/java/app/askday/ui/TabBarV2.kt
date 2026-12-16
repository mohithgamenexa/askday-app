package app.askday.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** Which tab a screen belongs to: People holds Friends and World, Me holds History and Memories. */
fun tabOf(route: Route): Route? = when (route) {
    Route.Today -> Route.Today
    Route.Groups -> Route.Groups
    Route.Friends, Route.Discover -> Route.Friends
    Route.Me, Route.History, Route.Memories -> Route.Me
    else -> null
}

/**
 * The floating tab bar: four tabs. The selected one is a mint pill with its name;
 * the others show just their icon.
 */
@Composable
fun AskTabBar(route: Route) {
    val c = colors
    val tabs = listOf(
        Triple(Route.Today, "Today", Ico.Sun),
        Triple(Route.Groups, "Groups", Ico.Groups),
        Triple(Route.Friends, "People", Ico.Globe),
        Triple(Route.Me, "Me", Ico.User),
    )
    val current = tabOf(route)
    val shape = RoundedCornerShape(26.dp)
    Box(Modifier.fillMaxSize().navigationBarsPadding().padding(horizontal = 16.dp, vertical = 12.dp), contentAlignment = Alignment.BottomCenter) {
        Row(
            Modifier
                .fillMaxWidth()
                .height(68.dp)
                .shadow(18.dp, shape, ambientColor = Color(0x330B1211), spotColor = Color(0x330B1211))
                .clip(shape)
                .background(c.bar)
                .border(1.dp, c.line, shape)
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            for ((r, label, icon) in tabs) {
                val active = r == current
                Row(
                    Modifier
                        .weight(if (active) 1.6f else 1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(20.dp))
                        .then(if (active) Modifier.background(Brand.mint) else Modifier)
                        .semantics { selected = active }
                        .tap(label = label, scaleTo = 0.92f) { if (r != route) Nav.tab(r) },
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AskIcon(icon, if (active) Brand.onHero else c.muted, if (active) 20.dp else 22.dp, if (active) 2.2f else 2f)
                    if (active) Txt(label, 14, FontWeight.Bold, Brand.onHero, maxLines = 1)
                }
            }
        }
    }
}
