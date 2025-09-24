package com.example.randomusergenerator.ui.home

import com.example.randomusergenerator.data.model.User
import com.example.randomusergenerator.data.repository.UserRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.test.advanceUntilIdle
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

private class FakeRepo(
    private val user: User = User("Jane Doe","jane@example.com","555-1234","Seattle","USA","pic")
) : UserRepository {
    override suspend fun getRandomUser() = user
    override suspend fun getUsers(count: Int) = listOf(user)
    override suspend fun saveLastUser(user: User) {}
    override fun observeLastUser(): Flow<User?> = flowOf(user)
}

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private lateinit var vm: HomeViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        vm = HomeViewModel(FakeRepo())
    }

    @org.junit.After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initialState_containsSavedUser() = runTest(dispatcher) {
        advanceUntilIdle()
        assertEquals("Jane Doe", vm.state.value.topUser?.fullName)
    }

    @Test
    fun fetchAnother_updatesUser() = runTest(dispatcher) {
        vm.fetchAnother()
        advanceUntilIdle()
        assertEquals("Jane Doe", vm.state.value.topUser?.fullName)
    }

    @Test
    fun refreshList_loadsUsers() = runTest(dispatcher) {
        vm.refreshList()
        advanceUntilIdle()
        assertEquals(1, vm.state.value.users.size)
    }

}