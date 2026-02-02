package com.example.leboncointestapp.domain

import com.example.leboncointestapp.data.BanksListRepository
import com.example.leboncointestapp.domain.mappers.BankMapper
import com.example.leboncointestapp.domain.models.BanksList
import com.example.leboncointestapp.utils.mapOnSuccess
import kotlinx.coroutines.flow.Flow

class GetBanksListUseCase(
    private val banksListRepository: BanksListRepository,
    private val bankMapper: BankMapper
) {
    fun getBanksList(): Flow<Result<BanksList>> {
        return banksListRepository.getBanksList()
            .mapOnSuccess { banks ->
                val (caBanks, otherBanks) = banks.partition { it.isCA }
                val sortedCABanks = caBanks.sortedBy { it.name }
                val sortedOtherBanks = otherBanks.sortedBy { it.name }
                BanksList(
                    CABanks = bankMapper.toBankList(sortedCABanks),
                    otherBanks = bankMapper.toBankList(sortedOtherBanks)
                )
            }
    }
}