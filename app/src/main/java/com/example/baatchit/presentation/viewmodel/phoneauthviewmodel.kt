package com.example.baatchit.presentation.viewmodel

import android.app.Activity
import android.graphics.Bitmap
import android.util.Base64
import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.baatchit.model.phoneauthuser
import com.google.firebase.Firebase
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.auth.auth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.database.FirebaseDatabase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.ByteArrayOutputStream
import java.util.concurrent.TimeUnit
import javax.inject.Inject

@HiltViewModel
class phoneauthviewmodel @Inject constructor(
    private val firebaseauth: FirebaseAuth,
    private val database: FirebaseDatabase
): ViewModel() {

    private val _authstate = MutableStateFlow<Authstate>(Authstate.ideal)
    val authstate = _authstate.asStateFlow()
    private val userRef = database.reference.child("users")

    fun sendverificationCode(phonenumber: String, activity: Activity) {
        _authstate.value = Authstate.loading

        val options = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

            override fun onCodeSent(id: String, token: PhoneAuthProvider.ForceResendingToken) {
                super.onCodeSent(id, token)
                _authstate.value = Authstate.CodeSent(id)
            }

            override fun onVerificationCompleted(credential: PhoneAuthCredential) {

                signinwithcredential(credential, context = activity)
            }

            override fun onVerificationFailed(exception: FirebaseException) {
                Log.e("error", exception.message.toString())
                _authstate.value = Authstate.Error(exception.message ?: "Verification Failed")

            }

        }

        val phoneAuthOptions = PhoneAuthOptions.newBuilder(firebaseauth)
            .setPhoneNumber(phonenumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(options)
            .build()

        PhoneAuthProvider.verifyPhoneNumber(phoneAuthOptions)

    }

    private fun signinwithcredential(credential: PhoneAuthCredential, context: Activity) {

        _authstate.value = Authstate.loading

        firebaseauth.signInWithCredential(credential)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = firebaseauth.currentUser
                    val phoneAuthuser = phoneauthuser(
                        userId = user?.uid ?: "",
                        phonenumber = user?.phoneNumber ?: "",

                        )
                    markuserassignedIn(context)
                    _authstate.value = Authstate.Sucess(phoneAuthuser)

                    fetchuserprofile(user?.uid ?: "")
                } else {
                    _authstate.value = Authstate.Error(task.exception?.message ?: "Sign- In Failed")

                }

            }


    }

    private fun markuserassignedIn(context: Activity) {
        val sharedPreferences = context.getSharedPreferences("user", Activity.MODE_PRIVATE)
        sharedPreferences.edit().putBoolean("issignedin", true).apply()
    }

    private fun fetchuserprofile(userid: String) {
        val userRef = userRef.child(userid)
        userRef.get().addOnSuccessListener { snapshot ->

            if (snapshot.exists()) {
                val userprofile = snapshot.getValue(phoneauthuser::class.java)
                if (userprofile != null) {
                    _authstate.value = Authstate.Sucess(userprofile)
                }
                //. _authstate.value = Authstate.Sucess(userprofile!!)
            } else {

            }
        }.addOnFailureListener {
            _authstate.value = Authstate.Error(it.message ?: "Failed to fetch user profile")
        }

    }
    fun verifyCode(otp: String, context: Activity){
        val curentAuthstate = _authstate.value
        if (curentAuthstate !is Authstate.CodeSent|| curentAuthstate.verificationId.isEmpty()){
            Log.e("error","Invalid verification state")
            _authstate.value = Authstate.Error("Invalid verification state")
            return

        }

        val credential = PhoneAuthProvider.getCredential(curentAuthstate.verificationId,otp)
        signinwithcredential(credential,context)
    }

    fun saveuserprofile(userid: String,name:String,status:String,profileimage: Bitmap?){

        val database = FirebaseDatabase.getInstance().reference

        val encodededimage= profileimage?.let {
            convertBitmapToBase64(it)
        }
        val userprofile = phoneauthuser(
            userId = userid,
            name = name,
            status = status,
            phonenumber = Firebase.auth.currentUser?.phoneNumber?:"",
            profileimage = encodededimage

        )
        database.child("users").child(userid).setValue(userprofile)

    }

    private fun convertBitmapToBase64(bitmap: Bitmap):String{

        val bytearrayoutputstream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG,100,bytearrayoutputstream)
        val bytearray= bytearrayoutputstream.toByteArray()

        return Base64.encodeToString(bytearray,Base64.DEFAULT)



    }

    fun resetAuthstate(){
        _authstate.value = Authstate.ideal
    }
    fun signout(activity: Activity){
        firebaseauth.signOut()

        val sharedPreferences= activity.getSharedPreferences("user",Activity.MODE_PRIVATE)
        sharedPreferences.edit().putBoolean("issignedin",false).apply()
        //_authstate.value = Authstate.ideal
    }
}


sealed class Authstate {
    object ideal : Authstate()
    object loading : Authstate()
    data class CodeSent(val verificationId: String) : Authstate()
    data class Sucess(val user: phoneauthuser) : Authstate()
    data class Error(val message: String) : Authstate()

}