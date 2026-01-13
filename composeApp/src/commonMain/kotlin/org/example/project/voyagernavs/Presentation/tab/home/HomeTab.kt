package org.example.project.voyagernavs.Presentation.tab.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import cafe.adriel.voyager.transitions.SlideTransition
import org.example.project.voyagernavs.Presentation.screen.home.HomeScreen

//for tabs we use a tab-navigator
//tabs will not hold data hence->objects
object HomeTab : Tab {

    @Composable
    override fun Content() {
//        Box(
//            modifier = Modifier.fillMaxSize(),
//            contentAlignment = Alignment.Center
//        ){
//            Text("Home Tab")
//        }
        //for nested navigation the hometab know holds a screen
        //we implement navigator here and pass home screen
        Navigator(HomeScreen()){navigator ->
            SlideTransition(navigator)
        }
    }

    override val options: TabOptions

        //specify a few things for the particular tab
        @Composable
        get() = remember {
            TabOptions(
                index = 0u,
                title = "Home",
                icon = null
            )
        }



}