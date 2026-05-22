package com.example.tpsynthese.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.tpsynthese.models.Pharmacie

@Database(entities = [Pharmacie::class] , version = 1)
abstract class AppDatabase : RoomDatabase(){

    abstract fun pharmacieDao() : PharmacieDao

    companion object {
        @Volatile private var INSTANCE : AppDatabase? = null

        fun getDatabase(context : Context) : AppDatabase{
            return INSTANCE?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "pharmacie_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}