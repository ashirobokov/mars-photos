package ru.ashirobokov.marsphotos.fake

import ru.ashirobokov.marsphotos.network.MarsApiService
import ru.ashirobokov.marsphotos.network.MarsPhoto

class FakeMarsApiService : MarsApiService {
    override suspend fun getPhotos(): List<MarsPhoto> {
        return FakeDataSource.photosList
    }
}