package com.example.baatchit.presentation.callscreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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

fun callscreen(navHostController: NavHostController) {

    val samplecall= listOf(
        call(image = R.drawable.ic_launcher_background, "name","10:00",false),
        call(image = R.drawable.ic_launcher_background, "name","10:00",true),
        call(image = R.drawable.ic_launcher_background, "name","10:00",false),
        call(image = R.drawable.ic_launcher_background, "name","10:00",false),
        call(image = R.drawable.ic_launcher_background, "name","10:00",true),
        call(image = R.drawable.ic_launcher_background, "name","10:00",false),
    )

    var isSearching by remember {
        mutableStateOf(false)
    }
    var search by remember {
        mutableStateOf("")
    }
    var showmenu by remember {
        mutableStateOf(false)
    }
    Scaffold(
        topBar = {
            Box(modifier = Modifier.fillMaxWidth()) {
                Column {
                    Row {
                        if (isSearching) {
                            TextField(value = search, onValueChange = {
                                search = it
                            }, placeholder = {
                                Text(text = "Search")

                            }, colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color.Transparent,
                                focusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent

                            ), modifier = Modifier.padding(start = 12.dp), singleLine = true
                            )
                        } else {
                            Text(
                                text = "Calls",
                                fontSize = 28.sp,
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(start = 12.dp, top = 4.dp)
                            )
                        }

                        Spacer(modifier = Modifier.weight(1f))
                        if (isSearching) {
                            IconButton(onClick = {
                                isSearching = false
                                search = ""
                            }

                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.close),
                                    contentDescription = "Search",
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        } else {

                            IconButton(onClick = { isSearching = true }) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Camera",
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            IconButton(onClick = {
                                showmenu = true
                            }) {
                                Icon(
                                    imageVector = Icons.Default.MoreVert,
                                    contentDescription = "Camera",
                                    modifier = Modifier.size(24.dp)
                                )
                                DropdownMenu(
                                    expanded = showmenu,
                                    onDismissRequest = { showmenu = false }) {
                                    DropdownMenuItem(
                                        text = { Text(text = "Settings") },
                                        onClick = { showmenu = false })
                                }
                            }
                        }
                    }
                    HorizontalDivider()
                }
            }
        },
        bottomBar = { bottomnavigation(navHostController, onClcik = {index->
            when(index){
                0->navHostController.navigate(routes.homescreen)
                1->navHostController.navigate(routes.updatescreen)
                2->navHostController.navigate(routes.communityscreen)
                3->navHostController.navigate(routes.callscreen)
            }
        }, selecteditem = 0) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {},
                containerColor = colorResource(R.color.orange),
                modifier = Modifier.size(64.dp),
                contentColor = Color.White
            ) {
                Icon(
                    painter = painterResource(R.drawable.call),
                    contentDescription = null,
                    modifier = Modifier.size(28.dp)
                )

            }
        }
    ) {
        Column(modifier = Modifier.padding(it)) {


            Spacer(modifier = Modifier.height(16.dp))
            favoratesection()

            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.orange)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Start a new Call",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = "Recent Calls",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            LazyColumn {

                items(samplecall){data->
                    callitemdesign(data)

                }
            }
        }
    }
}