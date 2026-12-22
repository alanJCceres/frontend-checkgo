package com.example.checkgo.core.domain.usecase

import com.example.checkgo.core.data.dto.ErrorResponseDto
import com.example.checkgo.core.data.dto.TimeResponseDto
import com.example.checkgo.core.data.repository.SharedRepository
import io.ktor.client.call.body
import javax.inject.Inject

class GetServerTimeUseCase @Inject constructor(
    private val repository: SharedRepository
) {
    suspend operator fun invoke():Result<TimeResponseDto>{
        try{
            val response = repository.getTimeUtc()
            return when(response.status.value){
                200->{
                    Result.success(response.body<TimeResponseDto>())
                }
                400 -> Result.failure(Exception("datos inválidos, por favor cierre la app y vuelva a ingresar"))
                409 -> {
                    val errorBody = response.body<ErrorResponseDto>()
                    Result.failure(Exception(errorBody.message))
                }
                else -> Result.failure(Exception("500: Error inesperado del servidor"))
            }
        }catch(e: Exception){
            return Result.failure(Exception("fallo de red o de proceso: ${e.message}"))
        }
    }
}