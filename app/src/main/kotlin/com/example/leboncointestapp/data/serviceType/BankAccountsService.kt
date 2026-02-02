package com.example.leboncointestapp.data.serviceType

import com.example.leboncointestapp.core.network.ServiceType
import com.example.leboncointestapp.data.models.BankModel
import io.ktor.http.HttpMethod

class BankAccountsService : ServiceType<List<BankModel>> {
    override val path: String
        get() = "/banks.json"
    override val method: HttpMethod
        get() = HttpMethod.Get
}