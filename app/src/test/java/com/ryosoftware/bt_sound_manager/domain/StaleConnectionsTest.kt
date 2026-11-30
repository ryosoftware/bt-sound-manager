package com.ryosoftware.bt_sound_manager.domain

import com.ryosoftware.bt_sound_manager.domain.usecase.StaleConnections
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StaleConnectionsTest {

    @Test
    fun linkStateWinsOverProfiles() {
        assertTrue(StaleConnections.shouldKeep(true, setOf(1), setOf(1)))
        assertFalse(StaleConnections.shouldKeep(false, emptySet(), emptySet()))
    }

    @Test
    fun dropsADeviceThatItsProfilesNoLongerList() {
        assertFalse(StaleConnections.shouldKeep(null, setOf(1, 2), setOf(1, 2, 3)))
    }

    @Test
    fun keepsADeviceWhenOneOfItsProfilesDidNotAnswer() {
        assertTrue(StaleConnections.shouldKeep(null, setOf(1, 2), setOf(1)))
    }

    @Test
    fun keepsADeviceThatNoProfileEverListed() {
        assertTrue(StaleConnections.shouldKeep(null, emptySet(), setOf(1)))
    }
}
