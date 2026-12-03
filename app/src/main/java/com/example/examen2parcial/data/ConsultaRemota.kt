package com.example.examen2parcial.data

import com.example.examen2parcial.model.Resultado
import java.io.IOException
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException

internal suspend fun <T> consultaRemota(consulta: suspend () -> T): Resultado<T> = try {
    Resultado.Exito(consulta())
} catch (e: CancellationException) {
    throw e
} catch (e: HttpException) {
    Resultado.Error("El servidor respondió con el código ${e.code()}.")
} catch (e: IOException) {
    Resultado.Error("No se pudo completar la conexión. Revisa tu red y vuelve a intentar.")
} catch (e: Exception) {
    Resultado.Error("No se pudieron interpretar los datos recibidos.")
}
