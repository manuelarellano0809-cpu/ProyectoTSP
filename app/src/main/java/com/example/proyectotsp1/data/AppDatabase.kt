package com.example.proyectotsp1.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Query("SELECT * FROM notas")
    fun getNotas(): Flow<List<Nota>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarNota(nota: Nota)

    @Delete
    suspend fun borrarNota(nota: Nota)

    @Query("SELECT * FROM pendientes WHERE esMeta = :esMeta")
    fun getPendientes(esMeta: Boolean): Flow<List<ItemPendiente>>

    @Insert
    suspend fun insertarPendiente(item: ItemPendiente)

    @Update
    suspend fun actualizarPendiente(item: ItemPendiente)

    @Delete
    suspend fun borrarPendiente(item: ItemPendiente)
}

@Database(entities = [Nota::class, ItemPendiente::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDao(): AppDao
}