package com.example.leboncointestapp.presentation.accounts.mappers

import com.example.leboncointestapp.R
import com.example.leboncointestapp.domain.models.BanksList
import com.example.leboncointestapp.presentation.accounts.AccountsPresenterActions
import com.example.leboncointestapp.presentation.accounts.models.BanksListScreenUIModel
import com.example.leboncointestapp.utils.StringProvider

interface BanksListScreenMapper {
    suspend fun mapToUIModel(
        banksList: BanksList,
        accountsPresenterActions: AccountsPresenterActions
    ): BanksListScreenUIModel
}

class BanksListScreenMapperImpl(
    private val bankSectionMapper: BankSectionMapper,
    private val stringProvider: StringProvider
) : BanksListScreenMapper {
    override suspend fun mapToUIModel(
        banksList: BanksList,
        accountsPresenterActions: AccountsPresenterActions
    ): BanksListScreenUIModel {
        return BanksListScreenUIModel(
            CABankSection =
                bankSectionMapper.toUIModel(
                    title = stringProvider.getString(R.string.Accounts_List_Screen_CA_Section_Title),
                    banksList.CABanks,
                    accountsPresenterActions
                ),
            otherBanksSection =
                bankSectionMapper.toUIModel(
                    stringProvider.getString(R.string.Accounts_List_Screen_Other_Banks_Section_Title),
                    banksList.otherBanks,
                    accountsPresenterActions
                )
        )
    }

}