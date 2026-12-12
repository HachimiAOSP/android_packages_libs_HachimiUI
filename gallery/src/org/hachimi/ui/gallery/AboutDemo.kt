// SPDX-License-Identifier: Apache-2.0

package org.hachimi.ui.gallery

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BatteryFull
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.settingslib.spa.framework.theme.SettingsShape
import com.android.settingslib.spa.widget.scaffold.SettingsScaffold
import com.android.settingslib.spa.widget.ui.Category
import com.android.settingslib.spa.widget.ui.Footer
import org.hachimi.ui.InfoCard
import org.hachimi.ui.SegmentedUsageBar
import org.hachimi.ui.UsageSegment

@Composable
internal fun DemoUsage() {
    val colors = MaterialTheme.colorScheme
    SegmentedUsageBar(
        total = 256,
        segments =
            listOf(
                UsageSegment(24, colors.primary),
                UsageSegment(38, colors.tertiary),
                UsageSegment(30, colors.secondary),
            ),
    )
}

private enum class Spec(val title: Int, val details: Int) {
    ANDROID(R.string.gallery_android, R.string.gallery_android_details),
    PROCESSOR(R.string.gallery_processor, R.string.gallery_processor_details),
    MEMORY(R.string.gallery_memory, R.string.gallery_memory_details),
    STORAGE(R.string.gallery_storage, R.string.gallery_storage_details),
    KERNEL(R.string.gallery_kernel, R.string.gallery_kernel_details),
    BATTERY(R.string.gallery_battery, R.string.gallery_battery_details),
    VERSION(R.string.gallery_version, R.string.gallery_version_details),
}

@Composable
internal fun AboutDemo() {
    var selected by rememberSaveable { mutableStateOf<Spec?>(null) }
    var deviceName by rememberSaveable { mutableStateOf("Xiaomi Pad 6S Pro") }
    var editing by rememberSaveable { mutableStateOf(false) }
    SettingsScaffold(title = stringResource(R.string.gallery_about)) { insets ->
        BoxWithConstraints(
            Modifier.padding(insets).fillMaxWidth(),
            contentAlignment = Alignment.TopCenter,
        ) {
            val wide = maxWidth >= 560.dp
            val colors = MaterialTheme.colorScheme
            val gap = Arrangement.spacedBy(10.dp)
            Column(
                Modifier.widthIn(max = 840.dp).fillMaxWidth().verticalScroll(rememberScrollState()),
                verticalArrangement = gap,
            ) {
                Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = gap) {
                    Row(Modifier.height(IntrinsicSize.Min), horizontalArrangement = gap) {
                        Box(
                            Modifier.weight(if (wide) 2f else 1f)
                                .fillMaxHeight()
                                .background(
                                    Brush.linearGradient(
                                        listOf(colors.primaryContainer, colors.tertiaryContainer)
                                    ),
                                    SettingsShape.CornerLarge2,
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            Image(
                                painterResource(R.drawable.hachimi_about_cat_logo),
                                contentDescription = null,
                                modifier =
                                    Modifier.widthIn(max = 200.dp).fillMaxWidth().padding(16.dp),
                            )
                        }
                        Column(Modifier.weight(1f), verticalArrangement = gap) {
                            InfoCard(
                                stringResource(R.string.gallery_android),
                                "17",
                                { selected = Spec.ANDROID },
                            )
                            InfoCard(
                                stringResource(R.string.gallery_device_name),
                                deviceName,
                                { editing = true },
                            )
                        }
                    }
                    Row(Modifier.height(IntrinsicSize.Min), horizontalArrangement = gap) {
                        InfoCard(
                            label = stringResource(R.string.gallery_processor),
                            value = "Snapdragon 8 Gen 2",
                            onClick = { selected = Spec.PROCESSOR },
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                            colors =
                                CardDefaults.cardColors(
                                    containerColor = colors.secondaryContainer,
                                    contentColor = colors.onSecondaryContainer,
                                ),
                            icon = { Icon(Icons.Rounded.Memory, contentDescription = null) },
                        )
                        InfoCard(
                            label = stringResource(R.string.gallery_memory),
                            value = "12 GB",
                            onClick = { selected = Spec.MEMORY },
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                            colors =
                                CardDefaults.cardColors(
                                    containerColor = colors.tertiaryContainer,
                                    contentColor = colors.onTertiaryContainer,
                                ),
                        )
                    }
                    if (!wide) StorageCard(Modifier.fillMaxWidth()) { selected = Spec.STORAGE }
                    Row(Modifier.height(IntrinsicSize.Min), horizontalArrangement = gap) {
                        if (wide) {
                            StorageCard(Modifier.weight(2f).fillMaxHeight()) {
                                selected = Spec.STORAGE
                            }
                        }
                        InfoCard(
                            label = stringResource(R.string.gallery_kernel),
                            value = "5.15.220",
                            onClick = { selected = Spec.KERNEL },
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                        )
                        InfoCard(
                            label = stringResource(R.string.gallery_battery),
                            value = "82%",
                            onClick = { selected = Spec.BATTERY },
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                            icon = { Icon(Icons.Rounded.BatteryFull, contentDescription = null) },
                        )
                    }
                }
                Category {
                    DemoLink(stringResource(R.string.gallery_version), "17.2") {
                        selected = Spec.VERSION
                    }
                }
                Footer(stringResource(R.string.gallery_simulated))
            }
        }
    }
    selected?.let { spec ->
        DetailsDialog(stringResource(spec.title), stringResource(spec.details)) { selected = null }
    }
    if (editing) {
        var draft by rememberSaveable { mutableStateOf(deviceName) }
        AlertDialog(
            onDismissRequest = { editing = false },
            title = { Text(stringResource(R.string.gallery_device_name)) },
            text = {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    singleLine = true,
                    label = { Text(stringResource(R.string.gallery_demo_name)) },
                )
            },
            confirmButton = {
                TextButton(
                    enabled = draft.isNotBlank(),
                    onClick = {
                        deviceName = draft.trim()
                        editing = false
                    },
                ) {
                    Text(stringResource(android.R.string.ok))
                }
            },
            dismissButton = {
                TextButton(onClick = { editing = false }) {
                    Text(stringResource(android.R.string.cancel))
                }
            },
        )
    }
}

@Composable
private fun StorageCard(modifier: Modifier, onClick: () -> Unit) {
    InfoCard(
        label = stringResource(R.string.gallery_storage),
        value = stringResource(R.string.gallery_usage),
        onClick = onClick,
        modifier = modifier,
        icon = { Icon(Icons.Rounded.Storage, contentDescription = null) },
        supportingContent = { DemoUsage() },
    )
}
