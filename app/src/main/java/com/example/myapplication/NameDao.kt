package com.example.myapplication

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NameDao {
    @Insert
    suspend fun insert(name: Name)

    @Query("SELECT * FROM names") // Make sure "name_table" is your table's name
    suspend fun getAll(): List<Name>
    // ----------------------------
}