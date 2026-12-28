package fr.snowcamp.meteo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import fr.snowcamp.meteo.di.initKoin
import fr.snowcamp.meteo.ui.PhonePreview
import org.koin.android.ext.koin.androidContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            initKoin {
                androidContext(this@MainActivity.applicationContext)
            }
            App()
        }
    }
}

@PhonePreview
@Composable
fun AppAndroidPreview() {
    App()
}
