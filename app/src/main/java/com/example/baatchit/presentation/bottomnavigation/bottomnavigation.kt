package com.example.baatchit.presentation.bottomnavigation

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.baatchit.R

@Composable

fun bottomnavigation(
    navHostController: NavHostController,
    onClcik: (index: Int) -> Unit,
    selecteditem: Int

) {
    val items = listOf(
        Navigationitem("chats", R.drawable.chatting, R.drawable.comment),
        Navigationitem("updates", R.drawable.refresh, R.drawable.refresh),
        Navigationitem("community", R.drawable.community, R.drawable.community),
        Navigationitem("call", R.drawable.call, R.drawable.call)
    )

    NavigationBar(containerColor = Color.White, modifier = Modifier.height(80.dp)) {

        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selecteditem == index,
                onClick = { onClcik(index) },
                label = {
                    if (selecteditem == index) {
                        Text(
                            text = item.name,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    } else {
                        Text(text = item.name, color = Color.Gray)
                    }
                },
                icon = {
                    Icon(
                        painter = if (index == selecteditem) painterResource(id = item.selectedicon) else painterResource(
                            id = item.unselectedicon
                        ),
                        contentDescription = null,
                        tint = if (index == selecteditem) Color.Black else Color.Gray,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.Green
                )
            )


        }
    }


}

data class Navigationitem(
    val name: String,
    @DrawableRes val selectedicon: Int,
    @DrawableRes val unselectedicon: Int
)