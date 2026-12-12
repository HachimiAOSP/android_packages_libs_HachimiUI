// SPDX-License-Identifier: Apache-2.0

package org.hachimi.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.android.settingslib.spa.framework.theme.SettingsDimension
import com.android.settingslib.spa.framework.theme.SettingsShape

/** Labeled value with an optional trailing glyph and space for a chart or supporting text. */
@Composable
fun InfoCard(
    label: String,
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: CardColors = CardDefaults.cardColors(),
    icon: (@Composable () -> Unit)? = null,
    supportingContent: (@Composable () -> Unit)? = null,
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        colors = colors,
        shape = SettingsShape.CornerLarge2,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(SettingsDimension.paddingLarge),
            verticalArrangement = Arrangement.spacedBy(SettingsDimension.paddingSmall),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(SettingsDimension.paddingSmall),
            ) {
                Text(label, Modifier.weight(1f), style = MaterialTheme.typography.titleSmall)
                icon?.invoke()
            }
            Text(value, style = MaterialTheme.typography.titleLarge)
            supportingContent?.invoke()
        }
    }
}
