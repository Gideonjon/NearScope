package com.authapp.nearscope.data

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object RpcClient {
    val api: NearRpcService = Retrofit.Builder()
        .baseUrl("https://rpc.testnet.near.org")
        .addConverterFactory(MoshiConverterFactory.create())
        .build()
        .create(NearRpcService::class.java)
}