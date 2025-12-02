package com.example.tcgtracker.data

import com.example.tcgtracker.data.dto.*
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

// URL base de tu microservicio Spring Boot
private const val BASE_URL = "http://10.0.2.2:8080/"

/**
 * Interfaz de Retrofit para el CRUD de Cartas.
 */
interface MyCardApiService {
    @GET("api/cards")
    suspend fun getCards(
        @Query("page") page: Int,
        @Query("size") size: Int,
        @Query("name") name: String? = null
    ): List<CardDto>

    @GET("api/cards/{id}")
    suspend fun getCardById(@Path("id") id: String): CardDto

    @POST("api/cards")
    suspend fun addCard(@Body card: CardDto): CardDto

    @PUT("api/cards/{id}")
    suspend fun updateCard(@Path("id") id: String, @Body card: CardDto): CardDto

    @DELETE("api/cards/{id}")
    suspend fun deleteCard(@Path("id") id: String): Response<Unit>
}

/**
 * NUEVA INTERFAZ: Endpoints para autenticación.
 */
interface AuthApiService {
    @POST("api/auth/register")
    suspend fun register(@Body registerRequest: RegisterRequest): AuthResponse

    @POST("api/auth/login")
    suspend fun login(@Body loginRequest: LoginRequest): AuthResponse
}


/**
 * Singleton para proporcionar las instancias de Retrofit.
 * Ahora proporciona tanto el servicio de cartas como el de autenticación.
 */
object ApiClient {
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val cardApiService: MyCardApiService by lazy {
        retrofit.create(MyCardApiService::class.java)
    }

    // Nueva instancia para el servicio de autenticación
    val authApiService: AuthApiService by lazy {
        retrofit.create(AuthApiService::class.java)
    }
}
