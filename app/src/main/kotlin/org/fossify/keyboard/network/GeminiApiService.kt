package org.fossify.keyboard.network

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface GeminiApiService {
    @POST("https://gemini.google.com/v1/grammar/correct")
    fun correctText(@Body requestBody: RequestBody): Call<CorrectedTextResponse>
}
