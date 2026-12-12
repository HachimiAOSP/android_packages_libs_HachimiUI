// SPDX-License-Identifier: Apache-2.0

package org.hachimi.ui.gallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.android.settingslib.spa.framework.common.SettingsPageProviderRepository
import com.android.settingslib.spa.framework.common.SpaEnvironment
import com.android.settingslib.spa.framework.common.SpaEnvironmentFactory
import com.android.settingslib.spa.framework.compose.localNavController
import com.android.settingslib.spa.framework.theme.SettingsTheme

class GalleryActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3ExpressiveApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (!SpaEnvironmentFactory.isReady()) {
            SpaEnvironmentFactory.reset(
                object : SpaEnvironment(applicationContext) {
                    override val isSpaExpressiveEnabled = true
                    override val pageProviderRepository = lazy {
                        SettingsPageProviderRepository(emptyList())
                    }
                }
            )
        }
        setContent {
            val nav = rememberNavController()
            SettingsTheme {
                MaterialExpressiveTheme(
                    colorScheme = MaterialTheme.colorScheme,
                    typography = MaterialTheme.typography,
                ) {
                    CompositionLocalProvider(nav.localNavController()) {
                        NavHost(navController = nav, startDestination = "catalog") {
                            composable("catalog") {
                                Catalog(
                                    openHome = { nav.navigate("home") { launchSingleTop = true } },
                                    openAbout = { nav.navigate("about") { launchSingleTop = true } },
                                )
                            }
                            composable("home") { HomeDemo() }
                            composable("about") { AboutDemo() }
                        }
                    }
                }
            }
        }
    }
}
