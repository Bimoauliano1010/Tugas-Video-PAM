import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.app.minggu7.App

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "LaporKampus") {
        App(driverFactory = DriverFactory())
    }
}