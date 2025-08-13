package com.example.baatchit.presentation.updatescreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.baatchit.R
import com.example.baatchit.presentation.bottomnavigation.bottomnavigation
import com.example.baatchit.presentation.navigation.routes


@Composable

fun updatescreen(navHostController: NavHostController) {

    val scrollState = rememberScrollState()

    val samplestatus = listOf(
        statusdata(image = R.drawable.ic_launcher_background, "Name", "10 min ago"),
        statusdata(image = R.drawable.ic_launcher_background, "Name", "10 min ago"),
        statusdata(image = R.drawable.ic_launcher_background, "Name", "10 min ago"),
        statusdata(image = R.drawable.ic_launcher_background, "Name", "10 min ago")
    )


    val samplechannels = listOf(
        Channels(image = R.drawable.ic_launcher_background, "Name", "10 min ago"),
        Channels(image = R.drawable.ic_launcher_background, "Name", "10 min ago"),
        Channels(image = R.drawable.ic_launcher_background, "Name", "10 min ago"),
        Channels(image = R.drawable.ic_launcher_background, "Name", "10 min ago")
    )
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {},
                containerColor = colorResource(R.color.orange),
                modifier = Modifier.size(64.dp),
                contentColor = Color.White
            ) {
                Icon(
                    painter = painterResource(R.drawable.camera),
                    contentDescription = null,
                    modifier = Modifier.size(28.dp)
                )

            }
        },
        bottomBar = {
            bottomnavigation(navHostController, onClcik = {index->
                when(index){
                    0->navHostController.navigate(routes.homescreen)
                    1->navHostController.navigate(routes.updatescreen)
                    2->navHostController.navigate(routes.communityscreen)
                    3->navHostController.navigate(routes.callscreen)
                }
            }, selecteditem = 0)
        },
        topBar = {
            topbar()
        }

    ) {

        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxWidth()
                .verticalScroll(scrollState)
        ) {

            Text(
                text = "Status",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(vertical = 8.dp, horizontal = 12.dp)
            )

            MyStatus()

            samplestatus.forEach {
                statusitem(satusdata = it)
            }


            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(color = Color.Gray)


            Text(
                text = "Channels",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(vertical = 8.dp, horizontal = 12.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {

                Text(text = "Stay updated on topics that matter to you.Find channels to follow below")

                Spacer(modifier = Modifier.height(32.dp))

                Text(text = "Find channels to follow")

                Spacer(modifier = Modifier.height(16.dp))



                samplechannels.forEach {
                    channelitemdesign(channels = it)
                }

            }
        }
    }
}