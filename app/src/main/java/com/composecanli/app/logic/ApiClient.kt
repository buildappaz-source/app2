package com.composecanli.app.logic

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

object ApiClient {
    private val jsonMediaType = "application/json; charset=utf-8".toMediaType()

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .build()

    private suspend fun executeRequest(
        url: String,
        method: String,
        jsonBody: String?
    ): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val builder = Request.Builder().url(url)
            when (method) {
                "POST" -> builder.post((jsonBody ?: "{}").toRequestBody(jsonMediaType))
                "PUT" -> builder.put((jsonBody ?: "{}").toRequestBody(jsonMediaType))
                "DELETE" -> builder.delete()
                else -> builder.get()
            }
            client.newCall(builder.build()).execute().use { response ->
                val body = response.body?.string().orEmpty()
                if (!response.isSuccessful) {
                    error("HTTP ${response.code}: ${body.take(180)}")
                }
                body
            }
        }
    }

    suspend fun getProfile(): Result<String> =
        executeRequest(url = "https://jsonplaceholder.typicode.com/users/1", method = "GET", jsonBody = null)

    suspend fun sendLogin(jsonBody: String = "{\"email\":\"mert.kaya@ornek.com\"}"): Result<String> =
        executeRequest(url = "https://jsonplaceholder.typicode.com/posts", method = "POST", jsonBody = jsonBody)

    suspend fun getUser(jsonBody: String = "{   \"ok\": true,   \"id\": \"--\",   \"name\": \"--\",   \"surname\": \"--\" }"): Result<String> =
        executeRequest(url = "https://digicallnet.duckdns.org/api/messages/get", method = "POST", jsonBody = jsonBody)
}
