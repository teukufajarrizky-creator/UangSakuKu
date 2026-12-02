```kotlin
package com.kelompok5.uangsakuku.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BelanjaDao {

    @Query("SELECT * FROM belanja ORDER BY tanggal DESC, id DESC")
    fun getSemua(): Flow<List<Belanja>>

    @Query("SELECT * FROM belanja WHERE id = :id")
    fun getById(id: Int): Flow<Belanja?>

    @Insert
    suspend fun tambah(belanja: Belanja)

    @Update
    suspend fun ubah(belanja: Belanja)

    @Query("DELETE FROM belanja WHERE id = :id")
    suspend fun hapusById(id: Int)

    @Query("DELETE FROM belanja")
    suspend fun hapusSemua()
}
