package com.example.librarywatch.data.remote

data class ValueRange(
    val range: String,
    val majorDimension: String = "ROWS",
    val values: List<List<Any>>
)

data class ValueRangeUpdateResponse(
    val spreadsheetId: String?,
    val updatedRange: String?,
    val updatedRows: Int?,
    val updatedColumns: Int?,
    val updatedCells: Int?
)
