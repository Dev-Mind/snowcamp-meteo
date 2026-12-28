package fr.snowcamp.meteo.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import kotlinx.datetime.LocalDate
import kotlinx.datetime.format
import kotlinx.datetime.format.DayOfWeekNames
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.char
import meteo.shared.generated.resources.Res
import meteo.shared.generated.resources.days_of_week
import org.jetbrains.compose.resources.stringArrayResource
import meteo.shared.generated.resources.months

@Composable
fun LocalDate.formatLocalized(): String {
    val days = stringArrayResource(Res.array.days_of_week)
    val months = stringArrayResource(Res.array.months)
    val dateFormat = remember(days) {
        LocalDate.Format {
            dayOfWeek(DayOfWeekNames(days))
            char(' ')
            day()
            char(' ')
            monthName(MonthNames(names = months))
        }
    }
    return format(dateFormat)
}
