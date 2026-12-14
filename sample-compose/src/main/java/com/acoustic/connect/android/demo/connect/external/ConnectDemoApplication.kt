/*
 * Copyright (C) 2026 Acoustic, L.P. All rights reserved.
 *
 * Licensed under the Acoustic License (the "License"); you may not use
 * this file except in compliance with the License. You may obtain a copy
 * at https://www.acoustic.com/licenses/acoustic-license
 *
 * Sample app provided "as is", without warranty of any kind.
 */
package com.acoustic.connect.android.demo.connect.external

import android.app.Application
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationManagerCompat
import com.acoustic.connect.android.demo.connect.external.analytics.AppStateSignals

/**
 * Registers the process-level analytics observers and creates the app's own notification channel.
 *
 * <p>The SDK itself is still initialised by `ConnectComposeUI.ConnectWrapper` in [MainActivity] —
 * that is the integration path this sample is meant to demonstrate. The app-state observers live
 * here because foreground/background and orientation are process facts that no single activity or
 * composition can see. The `app_updates` channel lives here so it exists before Connect push is
 * enabled: Connect posts to its own channel and keeps the ones the app has created.
 */
class ConnectDemoApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        AppStateSignals.install(this)
        NotificationManagerCompat.from(this).createNotificationChannel(
            NotificationChannelCompat.Builder("app_updates", NotificationManagerCompat.IMPORTANCE_LOW)
                .setName("App updates")
                .setSound(null, null)
                .build()
        )
    }
}
