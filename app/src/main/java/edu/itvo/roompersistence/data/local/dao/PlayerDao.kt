package edu.itvo.roompersistence.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import edu.itvo.roompersistence.data.local.entity.PlayerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlayerDao {
    @Insert(
        onConflict = OnConflictStrategy.REPLACE
    )
    suspend fun insertPlayer(
        player: PlayerEntity
    )
    @Query(
        "SELECT * FROM players ORDER BY fullName ASC"
    )
    fun getPlayers(): Flow<List<PlayerEntity>>
    @Delete
    suspend fun deletePlayer(
        player: PlayerEntity
    )
}