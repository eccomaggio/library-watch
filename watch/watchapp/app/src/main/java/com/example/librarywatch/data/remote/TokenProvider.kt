package com.example.librarywatch.data.remote

interface TokenProvider {
    suspend fun getAccessToken(): String?
    suspend fun invalidateToken()
}
