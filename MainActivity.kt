package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.auth.AuthScreen
import com.example.auth.signOutUser
import com.example.data.MuhanadOfflineDatabase
import com.example.data.MuhanadRepository
import com.example.data.PreferencesManager
import com.example.localization.AppStrings
import com.example.model.AppLanguage
import com.example.model.DarkThemeMode
import com.example.model.DifficultyLevel
import com.example.model.QuizMode
import com.example.ui.screens.ActiveQuizScreen
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.ProgressAndProfileScreen
import com.example.ui.screens.QuizResultScreen
import com.example.ui.screens.QuizSetupScreen
import com.example.ui.theme.IslamicGeometricBackground
import com.example.ui.theme.MuhanadTheme
import com.example.viewmodel.AppViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

object AppRoutes {
    const val HOME = "home"
    const val LIBRARY = "library"
    const val QUIZ = "quiz"
    const val PROGRESS = "progress"
    const val ADMIN = "admin"
    const val LESSON_DETAIL = "lesson/{lessonId}"
    fun lessonDetail(lessonId: String): String = "lesson/$lessonId"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MuhanadAppRoot()
        }
    }
}

@Composable
fun MuhanadAppRoot() {
    val context = LocalContext.current
    val prefs = remember(context) { PreferencesManager(context) }
    val prefLang by prefs.languageFlow.collectAsStateWithLifecycle(initialValue = AppLanguage.ENGLISH)
    val prefTheme by prefs.themeModeFlow.collectAsStateWithLifecycle(initialValue = DarkThemeMode.SYSTEM)
    val scope = rememberCoroutineScope()

    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }
    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth -> currentUser = auth.currentUser }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    val layoutDirection = if (prefLang.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        MuhanadTheme(
            darkThemeMode = prefTheme,
            isArabic = prefLang == AppLanguage.ARABIC
        ) {
            val user = currentUser
            if (user == null) {
                AuthScreen(
                    selectedLanguage = prefLang,
                    onSelectLanguage = { lang -> scope.launch { prefs.setLanguage(lang) } },
                    onAuthSuccess = { currentUser = Firebase.auth.currentUser }
                )
            } else {
                val uid = user.uid
                key(uid) {
                    val viewModel: AppViewModel = viewModel(
                        key = uid,
                        factory = viewModelFactory {
                            initializer {
                                val app = checkNotNull(this[APPLICATION_KEY])
                                val databaseId = app.getString(R.string.firestore_database_id)
                                val db = FirebaseFirestore.getInstance(databaseId)
                                val repo = MuhanadRepository(db)
                                val offlineDao = MuhanadOfflineDatabase.getInstance(app).downloadedLessonDao()
                                val appPrefs = PreferencesManager(app)
                                AppViewModel(
                                    repository = repo,
                                    offlineDao = offlineDao,
                                    prefs = appPrefs,
                                    currentUserId = uid,
                                    currentUserName = user.displayName ?: "Learner",
                                    currentUserEmail = user.email,
                                    isEmailVerified = user.isEmailVerified
                                )
                            }
                        }
                    )
                    AuthenticatedAppShell(viewModel = viewModel)
                }
            }
        }
    }
}

private data class NavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
private fun AuthenticatedAppShell(viewModel: AppViewModel) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }

    val language by viewModel.language.collectAsStateWithLifecycle()
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val isAdmin by viewModel.isAdmin.collectAsStateWithLifecycle()
    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val lessons by viewModel.lessons.collectAsStateWithLifecycle()
    val questions by viewModel.questions.collectAsStateWithLifecycle()
    val quizHistory by viewModel.quizHistory.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val lessonProgress by viewModel.lessonProgress.collectAsStateWithLifecycle()
    val offlineLessons by viewModel.offlineLessons.collectAsStateWithLifecycle()
    val contentReports by viewModel.contentReports.collectAsStateWithLifecycle()
    val dailyQuestion by viewModel.dailyQuestion.collectAsStateWithLifecycle()
    val continueLesson by viewModel.continueLesson.collectAsStateWithLifecycle()
    val quizSession by viewModel.quizSession.collectAsStateWithLifecycle()
    val statusMessage by viewModel.statusMessage.collectAsStateWithLifecycle()
    val errorBanner by viewModel.errorBanner.collectAsStateWithLifecycle()

    val strings = AppStrings.forLanguage(language)
    var selectedLibraryCategory by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(statusMessage) {
        statusMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearStatusMessage()
        }
    }

    LaunchedEffect(errorBanner) {
        errorBanner?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearErrorBanner()
        }
    }

    val navTabs = buildList {
        add(NavTab(AppRoutes.HOME, strings.navHome, Icons.Filled.Home, Icons.Outlined.Home, "nav_home"))
        add(NavTab(AppRoutes.LIBRARY, strings.navLibrary, Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Outlined.MenuBook, "nav_library"))
        add(NavTab(AppRoutes.QUIZ, strings.navQuiz, Icons.Filled.Quiz, Icons.Outlined.Quiz, "nav_quiz"))
        add(NavTab(AppRoutes.PROGRESS, strings.navProgress, Icons.Filled.School, Icons.Outlined.School, "nav_progress"))
        if (isAdmin) {
            add(NavTab(AppRoutes.ADMIN, strings.navAdmin, Icons.Filled.AdminPanelSettings, Icons.Outlined.AdminPanelSettings, "nav_admin"))
        }
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showNavBar = !quizSession.active && quizSession.completedSummary == null &&
        currentRoute in navTabs.map { it.route }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (showNavBar && !useRail) {
                    NavigationBar {
                        navTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo(AppRoutes.HOME) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                IslamicGeometricBackground()

                Row(modifier = Modifier.fillMaxSize()) {
                    if (showNavBar && useRail) {
                        NavigationRail {
                            navTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = {
                                        navController.navigate(tab.route) {
                                            popUpTo(AppRoutes.HOME) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label, maxLines = 1) },
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                        when {
                            quizSession.active -> {
                                ActiveQuizScreen(
                                    session = quizSession,
                                    strings = strings,
                                    language = language,
                                    bookmarks = bookmarks,
                                    onToggleOption = viewModel::toggleOptionSelection,
                                    onSubmitAnswer = { viewModel.submitCurrentAnswer(timedOut = false) },
                                    onNextOrFinish = viewModel::nextOrFinishQuiz,
                                    onToggleBookmark = { qId, catId ->
                                        viewModel.toggleBookmark("question", qId, catId)
                                    },
                                    onSubmitReport = { qId, qTitle, reason ->
                                        viewModel.submitContentReport("question", qId, qTitle, reason)
                                    },
                                    onQuitQuiz = viewModel::abandonQuiz
                                )
                            }

                            quizSession.completedSummary != null -> {
                                val summary = quizSession.completedSummary!!
                                QuizResultScreen(
                                    summary = summary,
                                    strings = strings,
                                    language = language,
                                    onOpenLesson = { lessonId ->
                                        viewModel.abandonQuiz()
                                        navController.navigate(AppRoutes.lessonDetail(lessonId))
                                    },
                                    onRetake = {
                                        viewModel.startQuiz(summary.mode, summary.categoryId, summary.level)
                                    },
                                    onDone = {
                                        viewModel.abandonQuiz()
                                    }
                                )
                            }

                            else -> {
                                NavHost(
                                    navController = navController,
                                    startDestination = AppRoutes.HOME
                                ) {
                                    composable(AppRoutes.HOME) {
                                        HomeScreen(
                                            strings = strings,
                                            language = language,
                                            userName = viewModel.currentUserName,
                                            userProfile = userProfile,
                                            categories = categories,
                                            lessons = lessons,
                                            dailyQuestion = dailyQuestion,
                                            continueLesson = continueLesson,
                                            recentResults = quizHistory,
                                            lessonProgress = lessonProgress,
                                            onLanguageChange = viewModel::setLanguage,
                                            onStartQuiz = { mode, catId, level, qId ->
                                                viewModel.startQuiz(mode, catId, level, qId)
                                            },
                                            onOpenCategory = { catId ->
                                                selectedLibraryCategory = catId
                                                navController.navigate(AppRoutes.LIBRARY) {
                                                    popUpTo(AppRoutes.HOME) { saveState = true }
                                                    launchSingleTop = true
                                                }
                                            },
                                            onOpenLesson = { lessonId ->
                                                navController.navigate(AppRoutes.lessonDetail(lessonId))
                                            },
                                            onOpenQuizTab = {
                                                navController.navigate(AppRoutes.QUIZ) {
                                                    popUpTo(AppRoutes.HOME) { saveState = true }
                                                    launchSingleTop = true
                                                }
                                            },
                                            onOpenProgressTab = {
                                                navController.navigate(AppRoutes.PROGRESS) {
                                                    popUpTo(AppRoutes.HOME) { saveState = true }
                                                    launchSingleTop = true
                                                }
                                            }
                                        )
                                    }

                                    composable(AppRoutes.LIBRARY) {
                                        LibraryScreen(
                                            strings = strings,
                                            language = language,
                                            categories = categories,
                                            lessons = lessons,
                                            questions = questions,
                                            bookmarks = bookmarks,
                                            lessonProgress = lessonProgress,
                                            offlineLessonIds = offlineLessons.map { it.id }.toSet(),
                                            selectedCategoryId = selectedLibraryCategory,
                                            onSelectCategory = { selectedLibraryCategory = it },
                                            onOpenLesson = { lessonId ->
                                                navController.navigate(AppRoutes.lessonDetail(lessonId))
                                            },
                                            onStartCategoryQuiz = { catId ->
                                                viewModel.startQuiz(QuizMode.CATEGORY, catId, DifficultyLevel.MIXED)
                                            }
                                        )
                                    }

                                    composable(AppRoutes.QUIZ) {
                                        QuizSetupScreen(
                                            strings = strings,
                                            language = language,
                                            categories = categories,
                                            onStartQuiz = { mode, catId, level ->
                                                viewModel.startQuiz(mode, catId, level)
                                            }
                                        )
                                    }

                                    composable(AppRoutes.PROGRESS) {
                                        ProgressAndProfileScreen(
                                            strings = strings,
                                            language = language,
                                            themeMode = themeMode,
                                            userName = viewModel.currentUserName,
                                            userEmail = viewModel.currentUserEmail,
                                            isAdmin = isAdmin,
                                            quizHistory = quizHistory,
                                            bookmarks = bookmarks,
                                            lessons = lessons,
                                            questions = questions,
                                            offlineLessons = offlineLessons,
                                            onLanguageChange = viewModel::setLanguage,
                                            onThemeChange = viewModel::setThemeMode,
                                            onOpenLesson = { lessonId ->
                                                navController.navigate(AppRoutes.lessonDetail(lessonId))
                                            },
                                            onOpenAdmin = {
                                                navController.navigate(AppRoutes.ADMIN) {
                                                    launchSingleTop = true
                                                }
                                            },
                                            onSignOut = {
                                                signOutUser(credentialManager, scope)
                                            }
                                        )
                                    }

                                    composable(AppRoutes.ADMIN) {
                                        AdminDashboardScreen(
                                            isAdmin = isAdmin,
                                            strings = strings,
                                            language = language,
                                            categories = categories,
                                            lessons = lessons,
                                            questions = questions,
                                            reports = contentReports,
                                            onSaveQuestion = viewModel::adminSaveQuestion,
                                            onDeleteQuestion = viewModel::adminDeleteQuestion,
                                            onSaveLesson = viewModel::adminSaveLesson,
                                            onSaveCategory = viewModel::adminSaveCategory,
                                            onReviewReport = viewModel::adminReviewReport,
                                            onPublishStarterCatalog = viewModel::adminPublishStarterCatalog
                                        )
                                    }

                                    composable(
                                        route = AppRoutes.LESSON_DETAIL,
                                        arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                                    ) { entry ->
                                        val lessonId = entry.arguments?.getString("lessonId") ?: ""
                                        val lesson = lessons.firstOrNull { it.id == lessonId }
                                            ?: offlineLessons.firstOrNull { it.id == lessonId }
                                        if (lesson != null) {
                                            val category = categories.firstOrNull { it.id == lesson.categoryId }
                                            val isBookmarked = bookmarks.any { it.itemType == "lesson" && it.itemId == lesson.id }
                                            val isCompleted = lessonProgress.any { it.lessonId == lesson.id && it.completed }
                                            val isOfflineSaved = offlineLessons.any { it.id == lesson.id }

                                            LessonDetailScreen(
                                                lesson = lesson,
                                                category = category,
                                                strings = strings,
                                                language = language,
                                                isBookmarked = isBookmarked,
                                                isCompleted = isCompleted,
                                                isOfflineSaved = isOfflineSaved,
                                                onBack = { navController.popBackStack() },
                                                onToggleBookmark = {
                                                    viewModel.toggleBookmark("lesson", lesson.id, lesson.categoryId)
                                                },
                                                onToggleCompleted = { viewModel.toggleLessonCompleted(lesson) },
                                                onToggleOffline = { viewModel.toggleOfflineDownload(lesson) },
                                                onStartCategoryQuiz = { catId ->
                                                    viewModel.startQuiz(QuizMode.CATEGORY, catId, DifficultyLevel.MIXED)
                                                },
                                                onSubmitReport = { reason ->
                                                    viewModel.submitContentReport("lesson", lesson.id, lesson.title(language), reason)
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
