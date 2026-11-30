package com.ryosoftware.bt_sound_manager.receiver

import android.annotation.SuppressLint
import android.app.AlarmManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.ryosoftware.bt_sound_manager.core.util.AppActions
import com.ryosoftware.bt_sound_manager.service.AutomationCoordinator
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

// The permission constant is only compared, which is safe on earlier versions.
@SuppressLint("InlinedApi")
@AndroidEntryPoint
class AutomationAlarmReceiver : BroadcastReceiver() {

    @Inject
    lateinit var automationCoordinator: AutomationCoordinator

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action !in HANDLED_ACTIONS) return
        val pendingResult = goAsync()
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            try {
                automationCoordinator.apply()
            } finally {
                pendingResult.finish()
            }
        }
    }

    private companion object {
        /**
         * Besides the alarm itself, the changes after which the next transition has
         * to be calculated or scheduled again.
         */
        val HANDLED_ACTIONS = setOf(
            AppActions.ACTION_AUTOMATION_ALARM,
            Intent.ACTION_TIME_CHANGED,
            Intent.ACTION_TIMEZONE_CHANGED,
            AlarmManager.ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED,
        )
    }
}
