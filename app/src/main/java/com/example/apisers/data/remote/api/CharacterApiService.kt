package com.example.apisers.data.remote.api

import com.example.apisers.data.remote.dto.CastItemDto
import com.example.apisers.data.remote.dto.PersonDto
import com.example.apisers.data.remote.dto.SearchPersonResultDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CharacterApiService {

    // Euphoria HBO — ID correcto: 28826
    @GET("shows/28826/cast")
    suspend fun getAllCharacters(): List<CastItemDto>

    @GET("people/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): PersonDto

    @GET("search/people")
    suspend fun searchCharacters(@Query("q") query: String): List<SearchPersonResultDto>
}
