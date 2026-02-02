package com.example.leboncointestapp.data.serviceType

import com.example.leboncointestapp.core.network.ServiceType
import com.example.leboncointestapp.data.models.AlbumModel
import io.ktor.http.HttpMethod

class AlbumsSongsServiceType: ServiceType<List<AlbumModel>> {
    override val path: String
        get() = "/img/shared/technical-test.json"
    override val method: HttpMethod
        get() = HttpMethod.Get
}