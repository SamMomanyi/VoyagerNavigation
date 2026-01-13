package org.example.project.voyagernavs.Presentation.tab.settings

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions

//for tabs we use a tab-navigator
//tabs will not hold data hence->objects
object SettingsTab : Tab {

    @Composable
    override fun Content() {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            Text("Settings Tab")
        }
    }

    override val options: TabOptions

        //specify a few things for the particular tab
        @Composable
        get() = remember {
            TabOptions(
                index = 2u,
                title = "Settings",
                icon = null
            )
        }



}