package com.example.coffeebliss.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface MemberDao {
    @Query("SELECT * FROM members WHERE id = :id")
    fun getMemberById(id: Int): Flow<Member?>

    @Query("SELECT * FROM members")
    fun getAllMembers(): Flow<List<Member>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMember(member: Member)

    @Update
    suspend fun updateMember(member: Member)

    @Query("UPDATE members SET points = points + :addedPoints WHERE id = :memberId")
    suspend fun addPoints(memberId: Int, addedPoints: Int)

    @Query("UPDATE members SET points = points - :redeemedPoints WHERE id = :memberId")
    suspend fun redeemPoints(memberId: Int, redeemedPoints: Int)

    @Query("SELECT * FROM transactions WHERE memberId = :memberId ORDER BY date DESC")
    fun getTransactionsForMember(memberId: Int): Flow<List<Transaction>>

    @Insert
    suspend fun insertTransaction(transaction: Transaction)
}
