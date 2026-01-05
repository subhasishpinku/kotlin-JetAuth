package com.online.jetauth.data.network.http

import com.online.jetauth.data.network.NetworkResult
import io.ktor.client.HttpClient
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.request.header
import io.ktor.client.request.request
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpMethod
import io.ktor.http.contentType
import io.ktor.http.path
import io.ktor.utils.io.errors.IOException
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import javax.inject.Inject

class NetworkClient @Inject constructor(
    private val json: Json,
    private val httpClient: HttpClient,
) {

    suspend fun <RESPONSE> get(
        url: String,
        queryParams: Map<String, String> = emptyMap(),
        headers: Map<String, String> = emptyMap(),
        responseSerializer: KSerializer<RESPONSE>,
    ): NetworkResult<RESPONSE> =
        execute {
            request(
                method = HttpMethod.Get,
                url = url,
                queryParams = queryParams,
                headers = headers,
                body = null,
                responseSerializer = responseSerializer
            )
        }

    suspend fun <REQUEST, RESPONSE> post(
        url: String,
        body: REQUEST?,
        queryParams: Map<String, String> = emptyMap(),
        headers: Map<String, String> = emptyMap(),
        responseSerializer: KSerializer<RESPONSE>,
    ): NetworkResult<RESPONSE> =
        execute {
            request(
                method = HttpMethod.Post,
                url = url,
                queryParams = queryParams,
                headers = headers,
                body = body,
                responseSerializer = responseSerializer
            )
        }

    suspend fun <REQUEST, RESPONSE> put(
        url: String,
        body: REQUEST?,
        queryParams: Map<String, String> = emptyMap(),
        headers: Map<String, String> = emptyMap(),
        responseSerializer: KSerializer<RESPONSE>,
    ): NetworkResult<RESPONSE> =
        execute {
            request(
                method = HttpMethod.Put,
                url = url,
                queryParams = queryParams,
                headers = headers,
                body = body,
                responseSerializer = responseSerializer
            )
        }

    suspend fun <RESPONSE> delete(
        url: String,
        queryParams: Map<String, String> = emptyMap(),
        headers: Map<String, String> = emptyMap(),
        responseSerializer: KSerializer<RESPONSE>,
    ): NetworkResult<RESPONSE> =
        execute {
            request(
                method = HttpMethod.Delete,
                url = url,
                queryParams = queryParams,
                headers = headers,
                body = null,
                responseSerializer = responseSerializer
            )
        }

    private suspend fun <T> execute(block: suspend () -> T): NetworkResult<T> =
        try {
            NetworkResult.success(block())
        } catch (e: ClientRequestException) {
            NetworkResult.clientError(e.response.status, parseErrorMessage(e.response))
        } catch (e: ServerResponseException) {
            NetworkResult.serverError(e.response.status, e.message)
        } catch (e: IOException) {
            NetworkResult.networkFailure("Network error: ${e.message}")
        } catch (e: SerializationException) {
            NetworkResult.parsingError("JSON parsing error: ${e.message}")
        } catch (e: Exception) {
            NetworkResult.unknownError("Unexpected error: ${e.message}")
        }

    private suspend fun parseErrorMessage(response: HttpResponse): String =
        try {
            json.decodeFromString(ErrorResponse.serializer(), response.bodyAsText()).message
        } catch (_: Exception) {
            "Unknown client error (${response.status})"
        }

    private suspend fun <REQUEST, RESPONSE> request(
        method: HttpMethod,
        url: String,
        queryParams: Map<String, String>,
        headers: Map<String, String>,
        body: REQUEST?,
        responseSerializer: KSerializer<RESPONSE>,
    ): RESPONSE {

        val response: HttpResponse = httpClient.request {
            this.method = method

            url {
                path(url)
                queryParams.forEach { (k, v) -> parameters.append(k, v) }
            }

            headers.forEach { (k, v) -> header(k, v) }

            if (body != null) {
                contentType(ContentType.Application.Json)
                setBody(body as Any)   // ✅ FIX: no reified generic
            }
        }

        return json.decodeFromString(
            responseSerializer,
            response.bodyAsText()
        )
    }
}

@Serializable
data class ErrorResponse(
    val message: String
)
