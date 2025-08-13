package com.example.baatchit.presentation.callscreen

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.baatchit.R


@Composable
@Preview(showSystemUi = true)
fun favoratesection() {


    val samplefavorites= listOf(
        favoritecontact(image = R.drawable.ic_launcher_background, "name"),
        favoritecontact(image = R.drawable.ic_launcher_background, "name"),
        favoritecontact(image = R.drawable.ic_launcher_background, "name"),
        favoritecontact(image = R.drawable.ic_launcher_background, "name")
        ,favoritecontact(image = R.drawable.ic_launcher_background, "name"),
        favoritecontact(image = R.drawable.ic_launcher_background, "name"),
        favoritecontact(image = R.drawable.ic_launcher_background, "name")
    )

    Column(modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)) {
        Text(
            text = "Favorities",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())) {

            samplefavorites.forEach{
                favorateIteam(it)
            }


        }
    }


}

data class favoritecontact(
    val image:Int,
    val name :String
)