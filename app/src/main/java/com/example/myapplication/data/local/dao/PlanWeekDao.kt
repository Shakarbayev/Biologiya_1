package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.PlanWeekEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlanWeekDao {
    @Query("SELECT * FROM plan_weeks ORDER BY weekNumber ASC")
    fun getAllWeeks(): Flow<List<PlanWeekEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeeks(weeks: List<PlanWeekEntity>)
}
