package com.ryosoftware.bt_sound_manager.domain.usecase

/** Decides about a device known as connected that no query reports any more. */
object StaleConnections {

    /**
     * @param linkConnected what the system says about the link, or null if unknown.
     * @param reportedBy profiles that listed the device since it connected.
     * @param answered profiles that answered the current query.
     */
    fun shouldKeep(
        linkConnected: Boolean?,
        reportedBy: Set<Int>,
        answered: Set<Int>,
    ): Boolean = linkConnected
        // Without information about the link, a device is only dropped when every
        // profile that used to list it has answered without it. Devices that no
        // profile ever listed are kept: they are only known by their events.
        ?: (reportedBy.isEmpty() || !answered.containsAll(reportedBy))
}
