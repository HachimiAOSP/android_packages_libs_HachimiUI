// SPDX-License-Identifier: Apache-2.0

package org.hachimi.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.progressSemantics
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.android.settingslib.spa.framework.theme.SettingsDimension
import com.android.settingslib.spa.framework.theme.SettingsShape

data class UsageSegment(val amount: Long, val color: Color)

/** Parts and total use the same units. An incomplete snapshot cannot overflow the track. */
@Composable
fun SegmentedUsageBar(total: Long, segments: List<UsageSegment>, modifier: Modifier = Modifier) {
    var remaining = total.coerceAtLeast(0)
    val parts =
        segments.mapNotNull { segment ->
            val amount = segment.amount.coerceIn(0, remaining)
            remaining -= amount
            if (amount == 0L) null else segment.copy(amount = amount)
        }
    val used = if (total > 0) (total - remaining).toFloat() / total else 0f
    Row(
        modifier
            .fillMaxWidth()
            .height(SettingsDimension.paddingSmall)
            .clip(SettingsShape.CornerFull)
            .progressSemantics(used)
            .background(MaterialTheme.colorScheme.surfaceContainerHighest)
    ) {
        for (part in parts) {
            Spacer(
                Modifier.weight(part.amount.toFloat() / total)
                    .fillMaxHeight()
                    .background(part.color)
            )
        }
        if (remaining > 0) Spacer(Modifier.weight(remaining.toFloat() / total))
    }
}
