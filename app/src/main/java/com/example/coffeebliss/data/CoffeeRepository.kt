package com.example.coffeebliss.data

import kotlinx.coroutines.flow.Flow

class CoffeeRepository(private val memberDao: MemberDao) {
    fun getMemberById(id: Int): Flow<Member?> = memberDao.getMemberById(id)
    
    fun getAllMembers(): Flow<List<Member>> = memberDao.getAllMembers()

    suspend fun insertMember(member: Member) = memberDao.insertMember(member)

    suspend fun updateMember(member: Member) = memberDao.updateMember(member)

    suspend fun addTransaction(transaction: Transaction) {
        memberDao.insertTransaction(transaction)
        memberDao.addPoints(transaction.memberId, transaction.pointsEarned)
    }

    fun getTransactionsForMember(memberId: Int): Flow<List<Transaction>> = 
        memberDao.getTransactionsForMember(memberId)

    suspend fun redeemReward(memberId: Int, points: Int) {
        memberDao.redeemPoints(memberId, points)
    }
}
