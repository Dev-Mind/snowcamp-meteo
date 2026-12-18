package fr.snowcamp.meteo.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import fr.snowcamp.meteo.PhonePreview
import fr.snowcamp.meteo.components.ButtonComponent
import fr.snowcamp.meteo.components.ButtonType
import fr.snowcamp.meteo.components.SkiingIcon
import fr.snowcamp.meteo.components.icons.MainlySunny
import fr.snowcamp.meteo.components.icons.Wind
import fr.snowcamp.meteo.theme.AppColor
import meteo.shared.generated.resources.Res
import meteo.shared.generated.resources.app_name
import meteo.shared.generated.resources.logo
import meteo.shared.generated.resources.menu_home
import meteo.shared.generated.resources.menu_meteo
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.stringResource

@Composable
@PhonePreview
fun AppLayout(navController: NavHostController = rememberNavController()) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AppColor.SecondaryColor,
                    titleContentColor = AppColor.OnSecondaryColor,
                ),
                title = {
                    Image(
                        bitmap = imageResource(Res.drawable.logo),
                        contentDescription = stringResource(Res.string.app_name),
                    )
                }
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = AppColor.SecondaryColor,
                contentColor = AppColor.OnSecondaryColor,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceAround,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    ButtonComponent(
                        buttonType = ButtonType.SECONDARY,
                        icon = SkiingIcon,
                        text = stringResource(Res.string.menu_home),
                        onClick = {
                            navController.navigate(Routes.HOME.name)
                        }
                    )
                    ButtonComponent(
                        buttonType = ButtonType.SECONDARY,
                        icon = MainlySunny,
                        text = stringResource(Res.string.menu_meteo),
                        onClick = {
                            navController.navigate(Routes.METEO.name)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .background(AppColor.BackgroundColor)
        ) {
            AppNavigation(navController = navController)
        }
    }
}
