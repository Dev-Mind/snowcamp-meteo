package fr.snowcamp.meteo.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import fr.snowcamp.meteo.theme.AppColor
import meteo.shared.generated.resources.Res
import meteo.shared.generated.resources.logo
import meteo.shared.generated.resources.menu_home
import meteo.shared.generated.resources.menu_meteo
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.stringResource

@Composable
@Preview
fun AppLayout(navController: NavHostController = rememberNavController()) {
    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Image(
                            bitmap = imageResource(Res.drawable.logo),
                            contentDescription = stringResource(Res.string.menu_meteo),
                            modifier = Modifier.fillMaxWidth().align(Alignment.Center)
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = AppColor.SecondaryColor)
                )
            },
            bottomBar = {
                BottomAppBar {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(Res.string.menu_home),
                            modifier = Modifier.clickable { navController.navigate(Routes.HOME.name) }
                        )
                        Text(
                            text = stringResource(Res.string.menu_meteo),
                            modifier = Modifier.clickable { navController.navigate(Routes.METEO.name) }
                        )
                    }
                }
            },
        ) { paddingValues ->
            Box(modifier = Modifier.padding(paddingValues)) {
                AppNavigation(navController)
            }
        }
    }
}
