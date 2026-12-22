package com.ryosoftware.bt_sound_manager.domain

import com.ryosoftware.bt_sound_manager.domain.model.BackgroundSettings
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BackgroundSettingsTest {

    @Test
    fun anyEnabledIsFalseByDefault() {
        val settings = BackgroundSettings()

        assertFalse(settings.anyEnabled)
    }

    @Test
    fun anyEnabledIsTrueWhenDetectionIsEnabled() {
        val settings = BackgroundSettings(detectBluetoothEvents = true)

        assertTrue(settings.anyEnabled)
    }
}
