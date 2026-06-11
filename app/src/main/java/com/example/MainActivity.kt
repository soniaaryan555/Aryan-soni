package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.SeroLionLogo
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.SeroAccent
import com.example.ui.theme.SeroBackground
import com.example.ui.theme.SeroNeutral
import com.example.ui.theme.SeroSurface

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        MainNavigationScaffold()
      }
    }
  }
}

@Composable
fun MainNavigationScaffold() {
  var currentScreen by remember { mutableStateOf(Screen.HOME) }

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = SeroBackground,
    topBar = {
      // Sticky top-bar with custom Sero Logo, serif title, and conversion-focused reserve button
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(SeroBackground.copy(alpha = 0.9f))
          .windowInsetsPadding(WindowInsets.statusBars)
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          // Logo & Wordmark
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.clickable { currentScreen = Screen.HOME }
          ) {
            SeroLionLogo(badgeSize = 0.85f)
            Text(
              text = "SERO",
              style = MaterialTheme.typography.titleMedium,
              color = SeroAccent,
              fontWeight = FontWeight.Bold,
              letterSpacing = 2.sp
            )
          }

          // Top Header action button
          Button(
            onClick = { currentScreen = Screen.VISIT_US },
            modifier = Modifier
              .height(36.dp)
              .testTag("nav_reserve_btn"),
            colors = ButtonDefaults.buttonColors(containerColor = SeroAccent),
            shape = RoundedCornerShape(100.dp),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 2.dp)
          ) {
            Text(
              text = "Reserve",
              style = MaterialTheme.typography.labelLarge,
              color = SeroBackground,
              fontWeight = FontWeight.Bold
            )
          }
        }

        // Bottom border line
        Divider(
          modifier = Modifier.align(Alignment.BottomCenter),
          thickness = 0.5.dp,
          color = SeroAccent.copy(alpha = 0.15f)
        )
      }
    },
    bottomBar = {
      // Bottom Navigation bar that strictly respects Safe Areas for gesture/3-button control bars
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .navigationBarsPadding() // Keep icons safely above the home gesture pill
          .padding(horizontal = 24.dp, vertical = 8.dp),
        contentAlignment = Alignment.BottomCenter
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(100.dp))
            .background(SeroSurface.copy(alpha = 0.95f))
            .border(1.dp, SeroAccent.copy(alpha = 0.35f), RoundedCornerShape(100.dp))
            .padding(horizontal = 12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceAround
        ) {
          val navItems = listOf(
            NavigationItem(Screen.HOME, Icons.Filled.Home, "Home"),
            NavigationItem(Screen.MENU, Icons.Filled.Restaurant, "Menu"),
            NavigationItem(Screen.ABOUT, Icons.Filled.Info, "About"),
            NavigationItem(Screen.VISIT_US, Icons.Filled.Place, "Visit Us")
          )

          navItems.forEach { item ->
            val isActive = currentScreen == item.screen
            
            Column(
              modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .clickable { currentScreen = item.screen }
                .testTag("nav_tab_${item.label.lowercase().replace(" ", "")}"),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.Center
            ) {
              Icon(
                imageVector = item.icon,
                contentDescription = item.label,
                tint = if (isActive) SeroAccent else SeroNeutral.copy(alpha = 0.5f),
                modifier = Modifier.size(20.dp)
              )
              
              Spacer(modifier = Modifier.height(2.dp))
              
              Text(
                text = item.label,
                fontSize = 10.sp,
                color = if (isActive) SeroAccent else SeroNeutral.copy(alpha = 0.5f),
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal
              )
            }
          }
        }
      }
    }
  ) { paddingValues ->
    // Dynamic smooth transition when switching tabs
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(top = paddingValues.calculateTopPadding()) // Spacer top bar
    ) {
      AnimatedContent(
        targetState = currentScreen,
        transitionSpec = {
          fadeIn(animationSpec = tween(180)) togetherWith fadeOut(animationSpec = tween(120))
        },
        label = "screen_trans"
      ) { targetScreen ->
        when (targetScreen) {
          Screen.HOME -> HomeScreen(onNavigateTo = { currentScreen = it })
          Screen.MENU -> MenuScreen()
          Screen.ABOUT -> AboutScreen()
          Screen.VISIT_US -> VisitUsScreen()
        }
      }
    }
  }
}

data class NavigationItem(
  val screen: Screen,
  val icon: androidx.compose.ui.graphics.vector.ImageVector,
  val label: String
)

