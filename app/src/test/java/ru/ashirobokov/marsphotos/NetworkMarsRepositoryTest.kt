package ru.ashirobokov.marsphotos

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import ru.ashirobokov.marsphotos.data.NetworkMarsPhotosRepository
import ru.ashirobokov.marsphotos.fake.FakeDataSource
import ru.ashirobokov.marsphotos.fake.FakeMarsApiService

class NetworkMarsRepositoryTest {

    @Test
    fun networkMarsPhotosRepository_getMarsPhotos_verifyPhotoList() = runTest {
        val repository = NetworkMarsPhotosRepository(
            marsApiService = FakeMarsApiService()
        )
        assertEquals(FakeDataSource.photosList, repository.getMarsPhotos())
    }

}