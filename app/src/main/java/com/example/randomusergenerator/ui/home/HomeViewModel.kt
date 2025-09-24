package com.example.randomusergenerator.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.randomusergenerator.data.model.User
import com.example.randomusergenerator.data.repository.UserRepository
import com.example.randomusergenerator.util.ErrorHandler
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val topUser: User? = null,
    val users: List<User> = emptyList(),
    val loadingTop: Boolean = false,
    val loadingList: Boolean = false,
    val errorResId: Int? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repo: UserRepository
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state: StateFlow<HomeUiState> = _state.asStateFlow()
    val uiState: StateFlow<HomeUiState> get() = state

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
        _state.update { it.copy(loadingTop = true, errorResId = null) }
        try {
            val user = repo.getRandomUser()
            repo.saveLastUser(user)
            _state.update { it.copy(topUser = user, loadingTop = false) }
        } catch (e: Exception) {
            _state.update { it.copy(loadingTop = false, errorResId = ErrorHandler.toMessageResId(e)) }
        }
    }

    fun refreshList(count: Int = 10) = viewModelScope.launch {
        _state.update { it.copy(loadingList = true, errorResId = null) }
        try {
            val users = repo.getUsers(count)
            _state.update { it.copy(users = users, loadingList = false) }
        } catch (e: Exception) {
            _state.update { it.copy(loadingList = false, errorResId = ErrorHandler.toMessageResId(e)) }
        }
    }
}