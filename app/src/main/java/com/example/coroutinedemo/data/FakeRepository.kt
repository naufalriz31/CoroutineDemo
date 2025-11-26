package com.example.coroutinedemo.data
import kotlinx.coroutines.delay

class FakeRepository {
    suspend fun fetchWelcomeMessage(): String {
        delay(2000L)
        return "Hello from coroutine! Data loaded successfully."
    }
}
