package com.example.librarywatch.data.remote

import javax.inject.Inject
import javax.inject.Named
import javax.inject.Singleton
import java.io.IOException

interface SheetsClient {
    suspend fun writeRowForLibrary(libraryId: String, rowIndex: Int, totals: Map<String, Int>)
}

@Singleton
class SheetsClientImpl @Inject constructor(
    private val api: SheetsApi,
    private val tokenProvider: TokenProvider,
    @Named("spreadsheetId") private val spreadsheetId: String,
    @Named("sheetName") private val sheetName: String
) : SheetsClient {

    private val orderedItemTypes = listOf("mono","pam","vol","iss","misc")

    override suspend fun writeRowForLibrary(libraryId: String, rowIndex: Int, totals: Map<String, Int>) {
        val row: MutableList<Any> = mutableListOf()
        row.add(libraryId)
        orderedItemTypes.forEach { t -> row.add(totals[t] ?: 0) }

        val range = "${sheetName}!A${rowIndex}:E${rowIndex}"
        val body = ValueRange(range = range, values = listOf(row))

        val resp = api.updateValues(spreadsheetId, range, "RAW", body)
        if (!resp.isSuccessful) {
            val code = resp.code()
            if (code == 401 || code == 403) {
                tokenProvider.invalidateToken()
                throw IOException("Unauthorized: ${resp.code()} ${resp.message()}")
            } else {
                throw IOException("Sheets update failed: ${resp.code()} ${resp.message()}")
            }
        }
    }
}
