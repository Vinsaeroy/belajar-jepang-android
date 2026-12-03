package id.jepang.belajar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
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
import id.jepang.belajar.ui.screens.QuizScreen
import id.jepang.belajar.ui.screens.SswExamScreen
import id.jepang.belajar.ui.screens.VocabScreen
import id.jepang.belajar.ui.theme.BelajarJepangTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val store = ProgressStore(applicationContext)
        setContent {
            BelajarJepangTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val nav = rememberNavController()
                    // Efek kelopak sakura jatuh dihapus atas permintaan
                    // pengguna — layar tanpa partikel bergerak.
                    Box(modifier = Modifier.fillMaxSize()) {
                        NavHost(
                            navController = nav,
                            startDestination = "home",
                            modifier = Modifier.fillMaxSize()
                        ) {
                            composable("home") { HomeScreen(store = store, onNavigate = { nav.navigate(it) }) }
                            composable("kana") { KanaScreen(store = store, onBack = { nav.popBackStack() }) }
                            composable("vocab") { VocabScreen(onBack = { nav.popBackStack() }) }
                            composable("kanji") { KanjiScreen(onBack = { nav.popBackStack() }) }
                            composable("grammar") { GrammarScreen(onBack = { nav.popBackStack() }) }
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
