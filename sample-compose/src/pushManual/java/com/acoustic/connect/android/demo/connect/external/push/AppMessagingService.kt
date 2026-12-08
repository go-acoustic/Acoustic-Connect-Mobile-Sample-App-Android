/*
 * Copyright (C) 2026 Acoustic, L.P. All rights reserved.
 *
 * Licensed under the Acoustic License (the "License"); you may not use
 * this file except in compliance with the License. You may obtain a copy
 * at https://www.acoustic.com/licenses/acoustic-license
 *
 * Sample app provided "as is", without warranty of any kind.
 */
package com.acoustic.connect.android.demo.connect.external.push

import android.util.Log
import com.acoustic.connect.android.connectmod.push.ConnectFcm
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

/**
 * The app's own messaging service in the manual-mode build. It receives every FCM push of the
 * app: Connect's go to `ConnectFcm`, which shows and tracks them as automatic mode does, and any
 * other is the app's to handle (here it is only logged). Every token goes to Connect too.
 */
class AppMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(message: RemoteMessage) {
        if (ConnectFcm.handleMessage(this, message)) return
        Log.d(TAG, "Another sender's push: the app handles it")
    }

    override fun onNewToken(token: String) {
        ConnectFcm.onNewToken(this, token)
    }

    private companion object {
        const val TAG = "ConnectSample"
    }
}
