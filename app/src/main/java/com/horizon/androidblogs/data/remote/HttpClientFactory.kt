package com.horizon.androidblogs.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

//object HttpClientFactory: es un singleton (solo una instancia global).
object HttpClientFactory {

    //create(engine: HttpClientEngine):
    // recibe un engine (por ejemplo, Android, CIO, OkHttp) y devuelve un cliente configurado con ese motor de red.
    fun create(engine: HttpClientEngine) : HttpClient {
        return HttpClient(engine) {

            //Agrega soporte para serializar/deserializar JSON automáticamente.
            //ignoreUnknownKeys = true → si la API devuelve campos extra que tu @Serializable no define, no falla.
            //Usa ContentType.Text.Plain como tipo MIME adicional (por si la API responde JSON con header text/plain en lugar de application/json).
            install(ContentNegotiation) {
                json(
                    json = Json { ignoreUnknownKeys = true },
                    contentType = ContentType.Text.Plain
                )
            }

            //Configura tiempos de espera:
            //socketTimeoutMillis: máximo tiempo de inactividad en la conexión.
            //requestTimeoutMillis: tiempo máximo total de la petición.
            install(HttpTimeout) {
                socketTimeoutMillis = 20_000L
                requestTimeoutMillis = 20_000L
            }

            //Habilita logs de todas las peticiones/respuestas HTTP.
            //LogLevel.ALL → loguea todo (headers, body, etc).
            //Logger.ANDROID → usa Logcat para imprimir los logs.
            install(Logging) {
                level = LogLevel.ALL
                logger = Logger.ANDROID
            }

            //Configura el Content-Type por defecto para cada request que hagas con este cliente.
            //Aquí lo pone como application/* genérico (Application.Any).
            defaultRequest {
                contentType(ContentType.Application.Any)
            }
        }
    }
}

/*
Explicación de los errores que tuvo
1ro:
install(ContentNegotiation) {
    json(
        json = Json { ignoreUnknownKeys = true },
        contentType = ContentType.Application.Any   // <--- agregado
    )
}

defaultRequest {
    contentType(ContentType.Application.Any)       // <--- modificado
}
Lo que pasó:
Ktor, por defecto, cuando instalas ContentNegotiation.json(), registra el tipo application/json.
Eso hace que en la cabecera Accept de las peticiones, el cliente envíe: Accept: application/json
Problema:
La API con la que trabaja el curso no devuelve su respuesta con application/json, sino con algo distinto (lo descubrimos después que era text/plain).
Entonces, si el servidor ve Accept: application/json pero no soporta ese tipo, puede ignorar o no responder como esperas.
Usar ContentType.Application.Any → básicamente decir "acepto cualquier tipo de contenido en vez de exigir application/json.
Esto hace que el servidor no se "queje" y responda igual.

2do:
json(
    json = Json { ignoreUnknownKeys = true },
    contentType = ContentType.Text.Plain   // <--- cambiado
)
Lo que pasó:
Cuando corrió la app, el logcat mostró:
Response header 'Content-Type: text/plain; charset=utf-8'
Request header 'Accept: application/*'
Es decir:

El servidor respondió con text/plain, no con application/json.

Aunque lo que manda el servidor es en realidad un JSON válido, está usando el content-type equivocado.

Problema:
Ktor, por defecto, solo intenta deserializar JSON si el Content-Type coincide con lo esperado (application/json).
Como llegó text/plain, no intentaba parsearlo.

Solución que aplicó:
Le dijo explícitamente al plugin:

"Oye, también considera text/plain como si fuera JSON".
Por eso puso:
contentType = ContentType.Text.Plain
De esa manera, aunque el servidor mande text/plain, Ktor usará el deserializador de JSON
* */