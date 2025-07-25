package ru.ashirobokov.marsphotos.fake

import ru.ashirobokov.marsphotos.data.MarsPhotosRepository
import ru.ashirobokov.marsphotos.network.MarsPhoto

class FakeNetworkMarsPhotosRepository : MarsPhotosRepository {
    override suspend fun getMarsPhotos(): List<MarsPhoto> {
        return FakeDataSource.photosList
    }
}