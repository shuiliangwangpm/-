package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.YuanDaBlue

// Breathtaking type-safe Route State Machine
sealed interface AppScreen {
    object Login : AppScreen
    object MainHub : AppScreen
    data class CourseDetail(val id: String) : AppScreen
    data class VideoPlayer(val id: String) : AppScreen
    data class CertDetail(val id: String) : AppScreen
    data class LiveRoom(val id: String) : AppScreen
}

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Edge-to-edge support configuration
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                val userSession by viewModel.userSession.collectAsState()

                // State backstack
                val screenHistory = remember { mutableStateListOf<AppScreen>() }
                
                // Get active screen
                val currentScreen = screenHistory.lastOrNull() ?: if (userSession != null) AppScreen.MainHub else AppScreen.Login

                // Navigate abstraction
                val navigateTo: (AppScreen) -> Unit = { screen ->
                    screenHistory.add(screen)
                }

                val navigateBack: () -> Unit = {
                    if (screenHistory.isNotEmpty()) {
                        screenHistory.removeAt(screenHistory.size - 1)
                    }
                }

                // Force login redirection if logged out, or auto redirect to main hub on login
                LaunchedEffect(userSession) {
                    if (userSession == null) {
                        screenHistory.clear()
                    } else if (currentScreen is AppScreen.Login) {
                        screenHistory.clear()
                        screenHistory.add(AppScreen.MainHub)
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    when (currentScreen) {
                        is AppScreen.Login -> {
                            LoginScreen(
                                viewModel = viewModel,
                                onLoginSuccess = {
                                    screenHistory.clear()
                                    screenHistory.add(AppScreen.MainHub)
                                }
                            )
                        }

                        is AppScreen.MainHub -> {
                            MainHubScaffold(
                                viewModel = viewModel,
                                navigateToCourse = { id -> navigateTo(AppScreen.CourseDetail(id)) },
                                navigateToCert = { id -> navigateTo(AppScreen.CertDetail(id)) },
                                navigateToLive = { id -> navigateTo(AppScreen.LiveRoom(id)) },
                                onLogout = { viewModel.logout() }
                            )
                        }

                        is AppScreen.CourseDetail -> {
                            CourseDetailScreen(
                                courseId = currentScreen.id,
                                viewModel = viewModel,
                                onBackClick = navigateBack,
                                onStartLesson = { id -> navigateTo(AppScreen.VideoPlayer(id)) }
                            )
                        }

                        is AppScreen.VideoPlayer -> {
                            VideoPlayerScreen(
                                courseId = currentScreen.id,
                                viewModel = viewModel,
                                onBackClick = navigateBack
                            )
                        }

                        is AppScreen.CertDetail -> {
                            CertDetailScreen(
                                certId = currentScreen.id,
                                viewModel = viewModel,
                                onBackClick = navigateBack,
                                onLinkCourseClick = { id -> navigateTo(AppScreen.CourseDetail(id)) }
                            )
                        }

                        is AppScreen.LiveRoom -> {
                            LiveBroadcastRoomScreen(
                                liveId = currentScreen.id,
                                viewModel = viewModel,
                                onBackClick = navigateBack
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MainHubScaffold(
    viewModel: MainViewModel,
    navigateToCourse: (String) -> Unit,
    navigateToCert: (String) -> Unit,
    navigateToLive: (String) -> Unit,
    onLogout: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            // Elegant M3 bottom navigation with active pills matching accessibility guidelines
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp,
                modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("首页", fontSize = 11.sp) },
                    modifier = Modifier.testTag("tab_home")
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.MenuBook, contentDescription = "Courses") },
                    label = { Text("课程证书", fontSize = 11.sp) },
                    modifier = Modifier.testTag("tab_courses")
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Default.Tv, contentDescription = "Live") },
                    label = { Text("班级直播", fontSize = 11.sp) },
                    modifier = Modifier.testTag("tab_live")
                )
                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    icon = { Icon(Icons.Default.SupportAgent, contentDescription = "AI") },
                    label = { Text("AI查询", fontSize = 11.sp) },
                    modifier = Modifier.testTag("tab_ai")
                )
                NavigationBarItem(
                    selected = selectedTab == 4,
                    onClick = { selectedTab = 4 },
                    icon = { Icon(Icons.Default.AccountCircle, contentDescription = "My") },
                    label = { Text("学业中心", fontSize = 11.sp) },
                    modifier = Modifier.testTag("tab_my")
                )
            }
        },
        contentWindowInsets = WindowInsets.safeDrawing,
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        when (selectedTab) {
            0 -> HomeScreenTab(
                viewModel = viewModel,
                onMenuClick = { action ->
                    when (action) {
                        "cert" -> selectedTab = 1
                        "course" -> selectedTab = 1
                        "class" -> selectedTab = 2
                        "lookup" -> selectedTab = 3
                    }
                },
                onCourseClick = navigateToCourse,
                onCertClick = navigateToCert,
                modifier = Modifier.padding(innerPadding)
            )

            1 -> CoursesCertsTab(
                viewModel = viewModel,
                onCourseClick = navigateToCourse,
                onCertClick = navigateToCert,
                modifier = Modifier.padding(innerPadding)
            )

            2 -> ClassesAndLiveTab(
                viewModel = viewModel,
                onClassClick = { /* Click seminar row acts as joining inquiry triggers */ },
                onLiveClick = navigateToLive,
                modifier = Modifier.padding(innerPadding)
            )

            3 -> AiLookupTab(
                viewModel = viewModel,
                modifier = Modifier.padding(innerPadding)
            )

            4 -> PersonalCenterTab(
                viewModel = viewModel,
                onLogoutClick = onLogout,
                onCourseClick = { id ->
                    if (id == "show_all") {
                        selectedTab = 1
                    } else {
                        navigateToCourse(id)
                    }
                },
                onCertClick = navigateToCert,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
