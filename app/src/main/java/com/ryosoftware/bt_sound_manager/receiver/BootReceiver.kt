package com.ryosoftware.bt_sound_manager.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.ryosoftware.bt_sound_manager.domain.repository.SettingsRepository
import com.ryosoftware.bt_sound_manager.service.AutomationCoordinator
import com.ryosoftware.bt_sound_manager.service.MaintenanceScheduler
import com.ryosoftware.bt_sound_manager.service.MonitorServiceController
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

@AndroidEntryPoint
class BootReceiver : BroadcastReceiver() {

    @Inject
    lateinit var maintenanceScheduler: MaintenanceScheduler

    @Inject
    lateinit var settingsRepository: SettingsRepository

    @Inject
    lateinit var serviceController: MonitorServiceController

    @Inject
    lateinit var automationCoordinator: AutomationCoordinator

    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED -> maintenanceScheduler.enqueueBoot()
            Intent.ACTION_MY_PACKAGE_REPLACED -> maintenanceScheduler.enqueuePackageReplaced()
            else -> return
        }
        // Android 12 and later only let a foreground service start from the
        // background in a few cases, such as while handling these broadcasts.
        val pendingResult = goAsync()
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            try {
                if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
                    automationCoordinator.onBootStarted()
                }
                serviceController.sync(settingsRepository.snapshot().background)
            } finally {
                pendingResult.finish()
            }
        }
    }
}
