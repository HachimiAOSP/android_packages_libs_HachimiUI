// SPDX-License-Identifier: Apache-2.0

package org.hachimi.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Shows both panes at the Launcher settings breakpoint. The host owns selection, back navigation
 * and scroll state. Each pane receives bounded space for its own scrolling.
 */
@Composable
fun AdaptiveSettingsPane(
    showDetail: Boolean,
    list: @Composable (expanded: Boolean) -> Unit,
    detail: @Composable (expanded: Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier.fillMaxSize()) {
        if (maxWidth >= 720.dp) {
            Row(Modifier.fillMaxSize()) {
                Box(Modifier.width(300.dp)) { list(true) }
                VerticalDivider()
                Box(Modifier.weight(1f)) { detail(true) }
            }
        } else if (showDetail) {
            detail(false)
        } else {
            list(false)
        }
    }
}
