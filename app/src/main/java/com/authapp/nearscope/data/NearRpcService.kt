package com.authapp.nearscope.data

import retrofit2.http.Body
import retrofit2.http.POST

interface NearRpcService {

    @POST("/")
    suspend fun call(@Body body: Map<String, Any>): Map<String, Any>
}