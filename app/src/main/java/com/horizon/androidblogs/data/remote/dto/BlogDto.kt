package com.horizon.androidblogs.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/*
* @Serializable → viene de kotlinx.serialization.Serializable, sirve para que la clase pueda ser convertida a/desde JSON.
* @SerialName("...") → sirve para mapear nombres de campos JSON a propiedades de tu data class.
*/
@Serializable
data class BlogDto(
    val id: Int,
    val title: String,
    @SerialName("thumbnail_url")
    val thumbnailUrl: String,
    @SerialName("content_url")
    val contentUrl: String
)
