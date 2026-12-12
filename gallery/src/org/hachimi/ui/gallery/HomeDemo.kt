// SPDX-License-Identifier: Apache-2.0

package org.hachimi.ui.gallery

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.Dock
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.settingslib.spa.widget.scaffold.SettingsScaffold
import com.android.settingslib.spa.widget.ui.Category
import com.android.settingslib.spa.widget.ui.Footer
import org.hachimi.ui.AdaptiveSettingsPane

private enum class Section(val text: Int, val icon: ImageVector) {
    GENERAL(R.string.gallery_general, Icons.Rounded.Palette),
    HOME(R.string.gallery_workspace, Icons.Rounded.Home),
    DOCK(R.string.gallery_dock, Icons.Rounded.Dock),
    DRAWER(R.string.gallery_drawer, Icons.Rounded.Apps),
    GESTURES(R.string.gallery_gestures, Icons.Rounded.TouchApp),
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun HomeDemo() {
    var selected by rememberSaveable { mutableStateOf<Section?>(null) }
    val active = selected ?: Section.GENERAL
    val listScroll = rememberScrollState()
    var themed by rememberSaveable { mutableStateOf(true) }
    var locked by rememberSaveable { mutableStateOf(false) }
    var labels by rememberSaveable { mutableStateOf(true) }
    var scale by rememberSaveable { mutableIntStateOf(100) }
    var taskbar by rememberSaveable { mutableStateOf(true) }
    var search by rememberSaveable { mutableStateOf(true) }
    var suggestions by rememberSaveable { mutableStateOf(true) }
    var keyboard by rememberSaveable { mutableStateOf(false) }
    var doubleTap by rememberSaveable { mutableStateOf(false) }

    SettingsScaffold(title = stringResource(R.string.gallery_home)) { insets ->
        AdaptiveSettingsPane(
            modifier = Modifier.padding(insets),
            showDetail = selected != null,
            list = { expanded ->
                Column(
                    Modifier.fillMaxWidth().verticalScroll(listScroll).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Section.entries.forEachIndexed { index, section ->
                        SegmentedListItem(
                            selected = expanded && active == section,
                            onClick = { selected = section },
                            shapes = ListItemDefaults.segmentedShapes(index, Section.entries.size),
                            leadingContent = { Icon(section.icon, contentDescription = null) },
                        ) {
                            Text(stringResource(section.text))
                        }
                    }
                }
            },
            detail = { expanded ->
                BackHandler(enabled = !expanded) { selected = null }
                key(active) {
                    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState())) {
                        Category(title = stringResource(active.text)) {
                            when (active) {
                                Section.GENERAL ->
                                    DemoSwitch(stringResource(R.string.gallery_themed), themed) {
                                        themed = it
                                    }
                                Section.HOME -> {
                                    DemoSwitch(stringResource(R.string.gallery_locked), locked) {
                                        locked = it
                                    }
                                    DemoSwitch(stringResource(R.string.gallery_labels), labels) {
                                        labels = it
                                    }
                                    DemoSlider(stringResource(R.string.gallery_scale), scale) {
                                        scale = it
                                    }
                                }
                                Section.DOCK -> {
                                    DemoSwitch(stringResource(R.string.gallery_taskbar), taskbar) {
                                        taskbar = it
                                    }
                                    DemoSwitch(
                                        stringResource(R.string.gallery_search_bar),
                                        search,
                                    ) {
                                        search = it
                                    }
                                }
                                Section.DRAWER -> {
                                    DemoSwitch(
                                        stringResource(R.string.gallery_suggestions),
                                        suggestions,
                                    ) {
                                        suggestions = it
                                    }
                                    DemoSwitch(
                                        stringResource(R.string.gallery_keyboard),
                                        keyboard,
                                    ) {
                                        keyboard = it
                                    }
                                }
                                Section.GESTURES ->
                                    DemoSwitch(
                                        stringResource(R.string.gallery_double_tap),
                                        doubleTap,
                                    ) {
                                        doubleTap = it
                                    }
                            }
                        }
                        Footer(stringResource(R.string.gallery_simulated))
                    }
                }
            },
        )
    }
}
