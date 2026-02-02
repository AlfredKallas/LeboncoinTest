package com.example.leboncointestapp.presentation.operations.mappers

import com.example.leboncointestapp.domain.models.Operation
import com.example.leboncointestapp.presentation.operations.models.OperationUIModel
import com.example.leboncointestapp.utils.DateFormatter
import com.example.leboncointestapp.utils.currencyformatter.CurrencyFormatter

interface OperationUiModelMapper {
    fun toUIModel(operation: Operation): OperationUIModel

    fun toUIModelList(operations: List<Operation>): List<OperationUIModel>
}

class OperationUiModelMapperImpl(
    private val dateFormatter: DateFormatter,
    private val currencyFormatter: CurrencyFormatter
): OperationUiModelMapper {
    override fun toUIModel(operation: Operation): OperationUIModel =
        OperationUIModel(
            id = operation.id.orEmpty(),
            title = operation.title.orEmpty(),
            date = operation.date?.let { dateFormatter.format(it) },
            balance = currencyFormatter.format(operation.amount)
        )

    override fun toUIModelList(operations: List<Operation>): List<OperationUIModel> =
        operations.map { toUIModel(it) }

}