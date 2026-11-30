package com.ryosoftware.bt_sound_manager.core.util

import javax.inject.Qualifier

/** The dispatcher for work that must not run on the main thread. */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class DefaultDispatcher
