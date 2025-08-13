package com.example.baatchit.di

import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.database.FirebaseDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object appmodule {
    @Provides
    @Singleton
    fun providefirebaseauth() :FirebaseAuth{

        return FirebaseAuth.getInstance()

    }

    @Provides
    @Singleton
    fun providefirebasedatabase():FirebaseDatabase{
        return FirebaseDatabase.getInstance()

    }
}