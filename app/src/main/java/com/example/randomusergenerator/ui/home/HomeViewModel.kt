package com.example.randomusergenerator.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.randomusergenerator.data.model.User
import com.example.randomusergenerator.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val topUser: User? = null,
    val list: List<User> = emptyList(),
    val loadingTop: Boolean = false,
    val loadingList: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repo: UserRepository
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state: StateFlow<HomeUiState> = _state.asStateFlow()

    init {
        // show persisted user (if any), then load list
        viewModelScope.launch {
            repo.observeLastUser().collect { saved ->
                _state.update { it.copy(topUser = saved) }
            }
        }
        refreshList()
        if (_state.value.topUser == null) fetchAnother()
    }

    fun fetchAnother() = viewModelScope.launch {
        _state.update { it.copy(loadingTop = true, error = null) }
        try {
            val user = repo.getRandomUser()
            repo.saveLastUser(user)
            _state.update { it.copy(topUser = user, loadingTop = false) }
        } catch (e: Exception) {
            _state.update { it.copy(loadingTop = false, error = e.message ?: "Error") }
        }
    }

    fun refreshList(count: Int = 10) = viewModelScope.launch {
        _state.update { it.copy(loadingList = true, error = null) }
        try {
            val users = repo.getUsers(count)
            _state.update { it.copy(list = users, loadingList = false) }
        } catch (e: Exception) {
            _state.update { it.copy(loadingList = false, error = e.message ?: "Error") }
        }
    }
}