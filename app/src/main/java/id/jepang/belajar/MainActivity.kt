package id.jepang.belajar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import id.jepang.belajar.data.ProgressStore
import id.jepang.belajar.ui.screens.ExamScreen
import id.jepang.belajar.ui.screens.FlashcardScreen
import id.jepang.belajar.ui.screens.GrammarScreen
import id.jepang.belajar.ui.screens.HomeScreen
import id.jepang.belajar.ui.screens.JftExamScreen
import id.jepang.belajar.ui.screens.KanaScreen
import id.jepang.belajar.ui.screens.KanjiScreen
import id.jepang.belajar.ui.screens.ModulScreen
import id.jepang.belajar.ui.screens.QuizScreen
import id.jepang.belajar.ui.screens.SswExamScreen
import id.jepang.belajar.ui.screens.VocabScreen
import id.jepang.belajar.ui.theme.BelajarJepangTheme
import id.jepang.belajar.ui.theme.MaxContentWidth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val store = ProgressStore(applicationContext)
        setContent {
            // Mode tampilan tersimpan (terang / gelap / sistem), bisa diubah
            // dari beranda. "system" mengikuti pengaturan HP.
            var themeMode by remember { mutableStateOf(store.themeMode()) }
            val darkTheme = when (themeMode) {
                "light" -> false
                "dark" -> true
                else -> isSystemInDarkTheme()
            }
            BelajarJepangTheme(darkTheme = darkTheme) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val nav = rememberNavController()
                    // Layout responsif: di layar lebar (tablet) konten
                    // dibatasi lebarnya dan diletakkan di tengah, supaya
                    // tidak melebar penuh. Di HP tidak ada perubahan.
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(modifier = Modifier.fillMaxWidth().widthIn(max = MaxContentWidth)) {
                            NavHost(
                            navController = nav,
                            startDestination = "home",
                            modifier = Modifier.fillMaxSize()
                        ) {
                            composable("home") {
                                HomeScreen(
                                    store = store,
                                    themeMode = themeMode,
                                    onThemeModeChange = { mode ->
                                        store.saveThemeMode(mode)
                                        themeMode = mode
                                    },
                                    onNavigate = { nav.navigate(it) }
                                )
                            }
                            composable("kana") { KanaScreen(store = store, onBack = { nav.popBackStack() }) }
                            composable("vocab") { VocabScreen(onBack = { nav.popBackStack() }) }
                            composable("kanji") { KanjiScreen(onBack = { nav.popBackStack() }) }
                            composable("grammar") { GrammarScreen(onBack = { nav.popBackStack() }) }
                            composable("modul") { ModulScreen(onBack = { nav.popBackStack() }) }
                            composable("quiz") { QuizScreen(store = store, onBack = { nav.popBackStack() }) }
                            composable("exam") { ExamScreen(store = store, onBack = { nav.popBackStack() }) }
                            composable("jft_exam") { JftExamScreen(store = store, onBack = { nav.popBackStack() }) }
                            composable("ssw_exam") { SswExamScreen(store = store, onBack = { nav.popBackStack() }) }
                            composable("flashcards") { FlashcardScreen(store = store, onBack = { nav.popBackStack() }) }
                        }
                        }
                    }
                }
            }
        }
    }
}
