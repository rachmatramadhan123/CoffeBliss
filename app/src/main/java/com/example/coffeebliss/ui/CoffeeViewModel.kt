package com.example.coffeebliss.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.coffeebliss.data.CoffeeRepository
import com.example.coffeebliss.data.Member
import com.example.coffeebliss.data.Transaction
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CoffeeViewModel(private val repository: CoffeeRepository) : ViewModel() {

    private val _selectedMember = MutableStateFlow<Member?>(null)
    val selectedMember: StateFlow<Member?> = _selectedMember.asStateFlow()

    private val _members = MutableStateFlow<List<Member>>(emptyList())
    val members: StateFlow<List<Member>> = _members.asStateFlow()

    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllMembers().collect {
                _members.value = it
                if (it.isNotEmpty() && _selectedMember.value == null) {
                    _selectedMember.value = it.first()
                }
            }
        }
    }

    fun selectMember(member: Member) {
        _selectedMember.value = member
        viewModelScope.launch {
            repository.getTransactionsForMember(member.id).collect {
                _transactions.value = it
            }
        }
    }

    fun registerMember(name: String, email: String, phone: String) {
        viewModelScope.launch {
            val newMember = Member(name = name, email = email, phone = phone)
            repository.insertMember(newMember)
        }
    }

    fun addTransaction(amount: Double) {
        val member = _selectedMember.value ?: return
        val points = (amount / 10000).toInt()
        val date = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date())
        
        viewModelScope.launch {
            val transaction = Transaction(
                memberId = member.id,
                amount = amount,
                pointsEarned = points,
                date = date
            )
            repository.addTransaction(transaction)
            // Refresh member data to get updated points
            repository.getMemberById(member.id).collect {
                if (it != null) _selectedMember.value = it
            }
        }
    }

    fun redeemReward(points: Int) {
        val member = _selectedMember.value ?: return
        if (member.points >= points) {
            viewModelScope.launch {
                repository.redeemReward(member.id, points)
                // Refresh member data
                repository.getMemberById(member.id).collect {
                    if (it != null) _selectedMember.value = it
                }
            }
        }
    }
}

class CoffeeViewModelFactory(private val repository: CoffeeRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CoffeeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CoffeeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
