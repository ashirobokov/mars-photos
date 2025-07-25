package ru.ashirobokov.marsphotos

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import ru.ashirobokov.marsphotos.fake.FakeDataSource
import ru.ashirobokov.marsphotos.fake.FakeNetworkMarsPhotosRepository
import ru.ashirobokov.marsphotos.rules.TestDispatcherRule
import ru.ashirobokov.marsphotos.ui.MarsUiState
import ru.ashirobokov.marsphotos.ui.MarsViewModel

class MarsViewModelTest {
    @get:Rule
    val testDispatcher = TestDispatcherRule()

    @Test
    fun marsViewModel_getMarsPhotos_verifyMarsUiStateSuccess() =
        runTest {
            val marsViewModel = MarsViewModel(
                marsPhotosRepository = FakeNetworkMarsPhotosRepository()
            )
            assertEquals(
                MarsUiState.Success(
                    "Success: ${FakeDataSource.photosList.size} Mars " +
                            "photos retrieved"
                ),
                marsViewModel.marsUiState
            )
        }
}