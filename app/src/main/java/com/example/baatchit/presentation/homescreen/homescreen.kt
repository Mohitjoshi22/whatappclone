package com.example.baatchit.presentation.homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavHostController
import com.example.baatchit.R
import com.example.baatchit.presentation.bottomnavigation.bottomnavigation
import com.example.baatchit.presentation.chat_box.chatlistbox
import com.example.baatchit.presentation.navigation.routes
import com.example.baatchit.presentation.viewmodel.Baseviewmodel
import com.google.firebase.auth.FirebaseAuth


@OptIn(ExperimentalMaterial3Api::class)
@Composable
//@Preview(showSystemUi = true)
fun homescreen(navHostController: NavHostController, homebaseviewmodel: Baseviewmodel) {

    var showpopup by remember { mutableStateOf(false) }

    val chatdata by homebaseviewmodel.chatlist.collectAsState()

    val userid = FirebaseAuth.getInstance().currentUser?.uid

    if (userid != null) {
        LaunchedEffect(userid) {

            homebaseviewmodel.getchatforuser(userid) { chats ->


            }

        }
    }

    var showmenu by remember { mutableStateOf(false) }

    Scaffold(floatingActionButton = {
        FloatingActionButton(
            onClick = { showpopup=true },
            containerColor = colorResource(id = R.color.orange), contentColor = Color.White,
            modifier = Modifier.size(60.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.newmessage),
                contentDescription = "search",
                modifier = Modifier.size(28.dp),
                tint = Color.White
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

        }) {
        Column(
            modifier = Modifier
                .padding(it)
                .background(color = Color.White)
        ) {

            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier.fillMaxWidth()) {
                var issearching by remember { mutableStateOf(false) }
                var searchtext by remember { mutableStateOf("") }
                var showmenu by remember { mutableStateOf(false) }

                if (issearching) {
                    TextField(value = searchtext, onValueChange = {
                        searchtext = it
                    }, placeholder = {
                        Text(text = "Search", color = Color.Gray)

                    },
                        singleLine = true,
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(start = 12.dp)
                            .fillMaxWidth(0.8f),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                        )
                    )
                } else {
                    Text(
                        text = "Baatchit",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.orange),
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(start = 12.dp)
                    )

                    Row(modifier = Modifier.align(Alignment.CenterEnd)) {

                        IconButton(onClick = { }) {
                            Icon(
                                painter = painterResource(R.drawable.camera),
                                contentDescription = "Camera",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        if (issearching) {
                            IconButton(onClick = {
                                issearching = false
                                searchtext = ""

                            }) {
                                Icon(
                                    painter = painterResource(R.drawable.close),
                                    contentDescription = "Camera",
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        } else {
                            IconButton(onClick = { issearching = true }) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Camera",
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            IconButton(onClick = {
                                showmenu = !showmenu
                            }) {
                                Icon(
                                    imageVector = Icons.Default.MoreVert,
                                    contentDescription = "Camera",
                                    modifier = Modifier.size(24.dp)
                                )
                                DropdownMenu(
                                    expanded = showmenu, onDismissRequest = { showmenu = false },
                                    modifier = Modifier.background(color = Color.White)
                                ) {
                                    DropdownMenuItem(
                                        text = { Text(text = "New group") },
                                        onClick = { showmenu = false })
                                    DropdownMenuItem(
                                        text = { Text(text = "New Broadcast") },
                                        onClick = { showmenu = false })
                                    DropdownMenuItem(
                                        text = { Text(text = "Linked devices") },
                                        onClick = { showmenu = false })
                                    DropdownMenuItem(
                                        text = { Text(text = "Starred messages") },
                                        onClick = { showmenu = false })
                                    DropdownMenuItem(text = { Text(text = "Settings") }, onClick = {
                                        showmenu = false
                                        navHostController.navigate(routes.settingscreen)
                                    })

                                }
                            }

                        }
                    }


                }

            }

            Spacer(modifier = Modifier.height(8.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(12.dp))

            if (showpopup) {
                Adduserpopup(onDismiss = { showpopup = false }, onUseradd = { newuser ->

                    homebaseviewmodel.addchat(newuser)

                }, baseviewmodel = homebaseviewmodel)
            }

            LazyColumn {
                items(chatdata) { chat ->

                    chatlistbox(chatdesignModel = chat, onClick = {
                        navHostController.navigate(
                            routes.Chatscreen.createRoutes(
                                phonenumber = chat.phonenumber ?: "Ok"
                            )
                        )
                    }, baseviewmodel = homebaseviewmodel)

                }
            }

        }

    }
}

@Composable
fun Adduserpopup(
    onDismiss: () -> Unit,
    onUseradd: (chatdesignModel) -> Unit,
    baseviewmodel: Baseviewmodel
) {
    var phonenumber by remember { mutableStateOf("") }
    var isseaching by remember { mutableStateOf(false) }
    var userfound by remember { mutableStateOf<chatdesignModel?>(null) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        TextField(
            value = phonenumber,
            onValueChange = { phonenumber = it },
            placeholder = { Text(text = "Enter phone number") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
            )
        )

        Row {

            Button(
                onClick = {
                    isseaching = true
                    baseviewmodel.searchuserbyphonenumber(phonenumber) { user ->
                        isseaching = false
                        if (user != null) {
                            userfound = user

                        } else {
                            userfound = null
                        }

                    }
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(colorResource(R.color.orange))
            ) {
                Text(text = "Search")

            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { onDismiss },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(colorResource(R.color.orange))
            ) {
                Text(text = "Cancel")

            }
        }

        if (isseaching) {
            Text(text = "Searching....", color = Color.Gray)

        }
        userfound?.let {
            Column {
                Text(text = "Name: ${it.name}")
                Button(onClick = {
                    onUseradd(it)
                    onDismiss()
                }, colors = ButtonDefaults.buttonColors(colorResource(R.color.orange))) {
                    Text(text = "Add To Chat")
                }
            }
        } ?: run {
            if (!isseaching) {
                Text(text = "No user found", color = Color.Gray)

            }

        }

    }


}