package com.example.randomusergenerator.data.local

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.randomusergenerator.data.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONObject

import javax.inject.Inject
import javax.inject.Singleton

private val Context.userDataStore by preferencesDataStore(name = "user_prefs")

@Singleton
class LocalDataSource @Inject constructor(
    private val appContext: Context
) {

    private val LAST_USER = stringPreferencesKey("last_user_json")

    suspend fun saveLastUser(user: User) {
        val json = JSONObject().apply {
            put("fullName", user.fullName)
            put("email", user.email)
            put("phone", user.phone)
            put("city", user.city)
            put("country", user.country)
            put("pictureUrl", user.pictureUrl)
        }.toString()
        appContext.userDataStore.edit { it[LAST_USER] = json }
    }

    fun observeLastUser(): Flow<User?> {
        return appContext.userDataStore.data.map { prefs: Preferences ->
            prefs[LAST_USER]?.let { str ->
                val o = JSONObject(str)
                User(
                    fullName = o.optString("fullName"),
                    email = o.optString("email"),
                    phone = o.optString("phone"),
                    city = o.optString("city"),
                    country = o.optString("country"),
                    pictureUrl = o.optString("pictureUrl")
                )
            }
        }
    }

}