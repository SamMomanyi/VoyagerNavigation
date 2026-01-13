package org.example.project

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.tab.CurrentTab
import cafe.adriel.voyager.navigator.tab.LocalTabNavigator
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabNavigator
import cafe.adriel.voyager.transitions.SlideTransition
import org.example.project.voyagernavs.Presentation.screen.home.HomeScreen
import org.example.project.voyagernavs.Presentation.tab.home.HomeTab
import org.example.project.voyagernavs.Presentation.tab.profile.ProfileTab
import org.example.project.voyagernavs.Presentation.tab.settings.SettingsTab
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import voyagernavigation.composeapp.generated.resources.Res
import voyagernavigation.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
//we specify a start destination here , we also use navHost here in Android
fun App() {
    MaterialTheme {
        TabNavigator(tab = HomeTab){
            Scaffold (
                bottomBar = {
                    NavigationBar {
                        TabNavigationItem(HomeTab)
                        TabNavigationItem(ProfileTab)
                        TabNavigationItem(SettingsTab)
                    }
                }
                    ){
                CurrentTab()
                }
            }
        }
//        Navigator(HomeScreen()) { navigator ->
//            //for transition
//            SlideTransition(navigator)
//        }
//    }
}
//we create three tabs one for each , we add an extension bar for each

    @Composable
    private fun RowScope.TabNavigationItem(tab: Tab) {
        val tabNavigator = LocalTabNavigator.current
        NavigationBarItem(
            selected = tabNavigator.current == tab,
            onClick = { tabNavigator.current = tab },
            label = { Text(tab.options.title) },
            icon = {}
        )
    }

