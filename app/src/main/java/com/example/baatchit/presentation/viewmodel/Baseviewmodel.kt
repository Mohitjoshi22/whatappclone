package com.example.baatchit.presentation.viewmodel

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import android.util.Log
import androidx.lifecycle.ViewModel
//import androidx.test.espresso.base.Default
import com.example.baatchit.model.message
import com.example.baatchit.presentation.homescreen.chatdesign
import com.example.baatchit.presentation.homescreen.chatdesignModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.ChildEventListener
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.ByteArrayInputStream
import java.io.InputStream

//import kotlin.io.encoding.Base64

class Baseviewmodel : ViewModel() {

    fun searchuserbyphonenumber(phonemumber: String, callback: (chatdesignModel?) -> Unit) {

        val currentUser = FirebaseAuth.getInstance().currentUser
        if (currentUser == null) {
            Log.e("Baseviewmodal", "user not autheticated")
            callback(null)
            return

        }

        val databasetrefrence = FirebaseDatabase.getInstance().getReference("users")
        databasetrefrence.orderByChild("phonenumber").equalTo(phonemumber)
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        val user = snapshot.children.first().getValue(chatdesignModel::class.java)
                        callback(user)
                    } else {
                        callback(null)

                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Log.e(
                        "Baseviewmodel",
                        "Error fetching user by phone number",
                        error.toException()
                    )
                    callback(null)
                }

            })

    }

    fun getchatforuser(userid: String, callback: (List<chatdesignModel>) -> Unit) {
        val chatref = FirebaseDatabase.getInstance().getReference("users/$userid/chats")
        chatref.orderByChild("userid").equalTo(userid)
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val chatlist = mutableListOf<chatdesignModel>()
                    for (childSnapshot in snapshot.children) {
                        val chat = childSnapshot.getValue(chatdesignModel::class.java)
                        if (chat != null) {
                            chatlist.add(chat)
                        }

                    }
                    callback(chatlist)
                }

                override fun onCancelled(error: DatabaseError) {
                    Log.e("Baseviewmodel", "Error fetching chat for user", error.toException())
                    callback(emptyList())
                }

            })
    }

    private val _chatlist = MutableStateFlow<List<chatdesignModel>>(emptyList())
    val chatlist = _chatlist.asStateFlow()

    init {
        loadchatdata()
    }

    private fun loadchatdata() {
        val currentUserid = FirebaseAuth.getInstance().currentUser?.uid
        if (currentUserid != null) {

            val chatref = FirebaseDatabase.getInstance().getReference("chats")
            chatref.orderByChild("userid").equalTo(currentUserid)
                .addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        val chatlist = mutableListOf<chatdesignModel>()
                        for (childSnapshot in snapshot.children) {
                            val chat = childSnapshot.getValue(chatdesignModel::class.java)
                            if (chat != null) {
                                chatlist.add(chat)
                            }
                        }
                        _chatlist.value = chatlist
                    }

                    override fun onCancelled(error: DatabaseError) {
                        Log.e("Baseviewmodel", "Error fetching chat data", error.toException())
                    }
                })
        }
    }

    fun addchat(newchat: chatdesignModel) {
        val currentUserid = FirebaseAuth.getInstance().currentUser?.uid
        if (currentUserid != null) {
            val newchatref = FirebaseDatabase.getInstance().getReference("chats").push()
            val chatwithuser = newchat.copy(currentUserid)
            newchatref.setValue(chatwithuser).addOnSuccessListener {
                Log.d("Baseviewmodel", "Chat added successfully")
            }.addOnFailureListener { exception ->
                Log.e("Baseviewmodel", "Error adding chat:${exception.message}")
            }
        } else {
            Log.e("Baseviewmodel", "User not authenticated")
        }
    }

    private val databaserefrence = FirebaseDatabase.getInstance().reference

    fun sendmessage(senderphonenumber: String, receiverphonenumber: String, messagetext: String) {
        val messageid = databaserefrence.push().key ?: return

        val message = message(
            senderphonenumber = senderphonenumber,
            message = messagetext,
            timestamp = System.currentTimeMillis()
        )
        databaserefrence.child("messages")
            .child(senderphonenumber)
            .child(receiverphonenumber)
            .child(messageid)
            .setValue(message)

        databaserefrence.child("messages")
            .child(receiverphonenumber)
            .child(senderphonenumber)
            .child(messageid)
            .setValue(message)
    }

    fun getmessage(
        senderphonenumber: String,
        receiverphonenumber: String,
        onnewmessage: (message) -> Unit
    ) {
        val messageRef = databaserefrence.child("messages")
            .child(senderphonenumber)
            .child(receiverphonenumber)
        messageRef.addChildEventListener(object : ChildEventListener {
            override fun onChildAdded(snapshot: DataSnapshot, previousChildName: String?) {
                val message = snapshot.getValue(message::class.java)
                if (message != null) {
                    onnewmessage(message)
                }
            }

            override fun onChildChanged(snapshot: DataSnapshot, previousChildName: String?) {

            }

            override fun onChildRemoved(snapshot: DataSnapshot) {

            }

            override fun onChildMoved(snapshot: DataSnapshot, previousChildName: String?) {

            }

            override fun onCancelled(error: DatabaseError) {

            }


        })

    }

    fun fetchlastmessageforchat(
        senderphonenumber: String,
        receiverphonenumber: String,
        onlastmessagefetched: (String, String) -> Unit
    ) {

        val chatref = FirebaseDatabase.getInstance().reference
            .child("messages")
            .child(senderphonenumber)
            .child(receiverphonenumber)

        chatref.orderByChild("timestamp").limitToLast(1)
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        val lastmessage =
                            snapshot.children.firstOrNull()?.child("message")?.value as? String
                        val timestamp =
                            snapshot.children.firstOrNull()?.child("timestamp")?.value as? String

                        onlastmessagefetched(lastmessage ?: "no message", timestamp ?: "--:--")

                    } else {
                        onlastmessagefetched("no message", "--:--")
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    onlastmessagefetched("no message", "--:--")
                }

            })
    }

    fun loadchatlist(
        currentuserphonenumber: String,
        onchatlistloaded: (List<chatdesignModel>) -> Unit
    ) {
        val chatlist = mutableListOf<chatdesignModel>()
        val chatref = FirebaseDatabase.getInstance().reference
            .child("chats")
            .child(currentuserphonenumber)

        chatref.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    snapshot.children.forEach { child ->
                        val phonenumber = child.key ?: return@forEach
                        val name = child.child("name").value as? String ?: "Unknown"
                        val profileimage = child.child("image").value as? String

                        fetchlastmessageforchat(currentuserphonenumber, phonenumber) { lastmessage, timestamp ->
                            chatlist.add(
                                chatdesignModel(
                                    name = name,
                                    phonenumber = phonenumber,
                                    profileimage = profileimage,
                                    message = lastmessage,
                                    time = timestamp,
                                    userid = child.key
                                )
                            )
                            if (chatlist.size == snapshot.childrenCount.toInt()) {
                                onchatlistloaded(chatlist)
                            }
                        }
                    }
                } else {
                    onchatlistloaded(emptyList())
                }
            }

            override fun onCancelled(error: DatabaseError) {
                onchatlistloaded(emptyList())
            }
        })
    }


    private fun decodebase64tobitmap(base64image: String): Bitmap?{
        return try {
            val decodedbyte= Base64.decode(base64image,Base64.DEFAULT)
            BitmapFactory.decodeByteArray(decodedbyte,0,decodedbyte.size)
        }catch (e:Exception){
            e.printStackTrace()
            null
        }

    }

    fun base64tobitmap(base64image: String):Bitmap?{
        return try {
            val decodedbyte= Base64.decode(base64image,Base64.DEFAULT)
            val inputStream:InputStream= ByteArrayInputStream(decodedbyte)
            BitmapFactory.decodeStream(inputStream)

        }catch (e:Exception) {
            e.printStackTrace()
            null
        }

    }
}
