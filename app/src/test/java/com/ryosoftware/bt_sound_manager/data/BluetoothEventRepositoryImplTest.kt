package com.ryosoftware.bt_sound_manager.data

import android.app.Application
import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.ryosoftware.bt_sound_manager.data.local.db.AppDatabase
import com.ryosoftware.bt_sound_manager.data.repository.BluetoothEventRepositoryImpl
import com.ryosoftware.bt_sound_manager.domain.model.BluetoothEvent
import com.ryosoftware.bt_sound_manager.domain.model.BluetoothEventType
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class)
class BluetoothEventRepositoryImplTest {

    private val database = Room.inMemoryDatabaseBuilder(
        ApplicationProvider.getApplicationContext<Context>(),
        AppDatabase::class.java,
    ).build()

    private val repository = BluetoothEventRepositoryImpl(
        dao = database.bluetoothEventDao(),
        database = database,
        clock = mockk(),
        settingsRepository = mockk(),
    )

    @After
    fun tearDown() = database.close()

    @Test
    fun deletesMoreEventsThanOneQueryAllows() = runBlocking {
        repository.replaceAllEvents(
            List(2_500) {
                BluetoothEvent(timeUtc = it.toLong(), type = BluetoothEventType.BLUETOOTH_ON)
            },
        )
        val ids = repository.getAllEvents().take(2_000).map { it.id }.toSet()

        repository.deleteEvents(ids)

        assertEquals(500, repository.getAllEvents().size)
    }
}
