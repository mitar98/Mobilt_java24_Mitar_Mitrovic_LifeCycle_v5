package com.example.lifecyclev5.data


import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map


private val Context.dataStore by preferencesDataStore(name = "user_prefs")


object UserPrefs {
    private val KEY_LOGGED_IN = booleanPreferencesKey("logged_in")
    private val KEY_USERNAME = stringPreferencesKey("username")
    private val KEY_AGE = intPreferencesKey("age")
    private val KEY_LICENSE = booleanPreferencesKey("license")
    private val KEY_GENDER = stringPreferencesKey("gender")
    private val KEY_EMAIL = stringPreferencesKey("email")
    private val KEY_EDU = stringPreferencesKey("education")


    suspend fun setLoggedIn(ctx: Context, value: Boolean) {
        ctx.dataStore.edit { it[KEY_LOGGED_IN] = value }
    }


    suspend fun setUsername(ctx: Context, username: String) {
        ctx.dataStore.edit { it[KEY_USERNAME] = username }
    }


    suspend fun isLoggedIn(ctx: Context): Boolean = ctx.dataStore.data.map { it[KEY_LOGGED_IN] ?: false }.first()


    fun profileFlow(ctx: Context): Flow<Profile> = ctx.dataStore.data.map { p ->
        Profile(
            age = p[KEY_AGE] ?: 0,
            hasDrivingLicense = p[KEY_LICENSE] ?: false,
            gender = p[KEY_GENDER] ?: "",
            email = p[KEY_EMAIL] ?: "",
            education = p[KEY_EDU] ?: ""
        )
    }


    suspend fun saveProfile(ctx: Context, profile: Profile) {
        ctx.dataStore.edit { p ->
            p[KEY_AGE] = profile.age
            p[KEY_LICENSE] = profile.hasDrivingLicense
            p[KEY_GENDER] = profile.gender
            p[KEY_EMAIL] = profile.email
            p[KEY_EDU] = profile.education
        }
    }
}