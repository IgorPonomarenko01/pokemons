package com.example.pokemontestbyponomarenkoigor.data.main

import com.example.pokemontestbyponomarenkoigor.domain.main.PokRepository
import kotlinx.coroutines.flow.Flow

class PokRepositoryImpl(
    private val pokDao: PokDao,
    private val networkClient: NetworkClient
) : PokRepository {

    override suspend fun getAllPoksFromServer(onProgress: (loaded: Int, total: Int) -> Unit) {
        try {
            val totalCount = try {
                networkClient.getTotalCount()
            } catch (e: Exception) {
                0
            }
            pokDao.deleteAllPokemons()

            val pageSize = 10
            var offset = 0

            while (offset < totalCount) {

                val page = networkClient.fetchPoksPage(pageSize, offset)
                if (page.isEmpty()) break

                pokDao.insertAll(page)

                offset += page.size
                onProgress(offset, totalCount)
            }
        } catch (e: NoInternetException) {
            throw e
        } catch (e: ServerErrorException) {
            throw e
        }
    }

    override fun getAllPoksFromRoom(): Flow<List<PokEntity>> = pokDao.getAllPoks()
    override suspend fun getPokById(pokId: Int): PokEntity {
        return pokDao.getPokById(pokId)
    }
}