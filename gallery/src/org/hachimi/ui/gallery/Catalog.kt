// SPDX-License-Identifier: Apache-2.0

package org.hachimi.ui.gallery

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.settingslib.spa.widget.preference.Preference
import com.android.settingslib.spa.widget.preference.PreferenceModel
import com.android.settingslib.spa.widget.preference.SliderPreference
import com.android.settingslib.spa.widget.preference.SliderPreferenceModel
import com.android.settingslib.spa.widget.preference.SwitchPreference
import com.android.settingslib.spa.widget.preference.SwitchPreferenceModel
import com.android.settingslib.spa.widget.scaffold.SearchScaffold
import com.android.settingslib.spa.widget.ui.Category
import com.android.settingslib.spa.widget.ui.CategoryTitle
import com.android.settingslib.spa.widget.ui.Footer
import org.hachimi.ui.InfoCard

@Composable
internal fun DemoLink(label: String, description: String, onNavigate: () -> Unit) {
    Preference(
        object : PreferenceModel {
            override val title = label
            override val summary = { description }
            override val onClick = onNavigate
        }
    )
}

@Composable
internal fun DemoSwitch(label: String, value: Boolean, update: (Boolean) -> Unit) {
    SwitchPreference(
        object : SwitchPreferenceModel {
            override val title = label
            override val checked = { value }
            override val onCheckedChange = update
        }
    )
}

@Composable
internal fun DemoSlider(label: String, value: Int, update: (Int) -> Unit) {
    val text = stringResource(R.string.gallery_percent, label, value)
    SliderPreference(
        object : SliderPreferenceModel {
            override val title = text
            override val initValue = value
            override val valueRange = 75..125
            override val onValueChange = update
        }
    )
}

@Composable
internal fun DetailsDialog(label: String, description: String, dismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = dismiss,
        title = { Text(label) },
        text = { Text(description) },
        confirmButton = {
            TextButton(onClick = dismiss) { Text(stringResource(android.R.string.ok)) }
        },
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun Catalog(openHome: () -> Unit, openAbout: () -> Unit) {
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var materialSwitch by rememberSaveable { mutableStateOf(true) }
    var spaSwitch by rememberSaveable { mutableStateOf(false) }
    var scale by rememberSaveable { mutableIntStateOf(100) }
    val home = stringResource(R.string.gallery_home)
    val about = stringResource(R.string.gallery_about)
    val storage = stringResource(R.string.gallery_storage)
    val examples = stringResource(R.string.gallery_examples)
    SearchScaffold(title = stringResource(R.string.gallery_name)) { bottom, query ->
        val filter = query().trim()
        fun matches(text: String) = text.contains(filter, ignoreCase = true)
        val homeMatch = matches("$examples $home")
        val aboutMatch = matches("$examples $about")
        val materialMatch =
            matches("MD3E MaterialExpressiveTheme SegmentedListItem Switch AlertDialog")
        val spaMatch =
            matches(
                "Spa Category SearchScaffold SettingsScaffold Preference SwitchPreference SliderPreference"
            )
        val paneMatch = matches("HachimiUI AdaptiveSettingsPane $home")
        val cardMatch = matches("HachimiUI InfoCard SegmentedUsageBar $storage")
        val scroll = key(filter) { rememberScrollState() }
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            Column(
                modifier =
                    Modifier.widthIn(max = 760.dp)
                        .fillMaxWidth()
                        .verticalScroll(scroll)
                        .padding(bottom = bottom + 16.dp)
            ) {
                if (homeMatch || aboutMatch) {
                    Category(title = examples) {
                        if (homeMatch)
                            DemoLink(home, stringResource(R.string.gallery_home_summary), openHome)
                        if (aboutMatch)
                            DemoLink(
                                about,
                                stringResource(R.string.gallery_about_summary),
                                openAbout,
                            )
                    }
                }
                if (materialMatch) {
                    CategoryTitle("MD3E")
                    Column(
                        Modifier.padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        SegmentedListItem(
                            checked = materialSwitch,
                            onCheckedChange = { materialSwitch = it },
                            shapes = ListItemDefaults.segmentedShapes(0, 2),
                            trailingContent = {
                                Switch(checked = materialSwitch, onCheckedChange = null)
                            },
                        ) {
                            Text("SegmentedListItem + Switch")
                        }
                        SegmentedListItem(
                            onClick = { showDialog = true },
                            shapes = ListItemDefaults.segmentedShapes(1, 2),
                        ) {
                            Text("AlertDialog")
                        }
                    }
                }
                if (spaMatch) {
                    Category(title = "Spa") {
                        DemoSwitch("SwitchPreference", spaSwitch) { spaSwitch = it }
                        DemoSlider("SliderPreference", scale) { scale = it }
                        DemoLink(
                            "SearchScaffold / SettingsScaffold",
                            stringResource(R.string.gallery_scaffolds),
                            openAbout,
                        )
                    }
                }
                if (paneMatch) {
                    Category(title = "HachimiUI") {
                        DemoLink(
                            "AdaptiveSettingsPane",
                            stringResource(R.string.gallery_panes),
                            openHome,
                        )
                    }
                }
                if (cardMatch) {
                    if (!paneMatch) CategoryTitle("HachimiUI")
                    InfoCard(
                        label = "InfoCard + SegmentedUsageBar",
                        value = stringResource(R.string.gallery_usage),
                        modifier = Modifier.padding(horizontal = 16.dp),
                        onClick = openAbout,
                        supportingContent = { DemoUsage() },
                    )
                }
                if (
                    !(homeMatch ||
                        aboutMatch ||
                        materialMatch ||
                        spaMatch ||
                        paneMatch ||
                        cardMatch)
                ) {
                    Footer(stringResource(R.string.gallery_empty))
                } else {
                    Footer(stringResource(R.string.gallery_simulated))
                }
            }
        }
    }
    if (showDialog) {
        DetailsDialog("AlertDialog", stringResource(R.string.gallery_simulated)) {
            showDialog = false
        }
    }
}
