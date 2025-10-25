package com.example.timeloggerv2

import androidx.room.*

@Dao
interface RecordDao {
    @Insert
    suspend fun insert(record: Record)

    @Update
    suspend fun update(record: Record)

    @Delete
    suspend fun delete(record: Record)

    @Query("SELECT * FROM records ORDER BY timestamp DESC")
    suspend fun getAllDesc(): List<Record>
}
