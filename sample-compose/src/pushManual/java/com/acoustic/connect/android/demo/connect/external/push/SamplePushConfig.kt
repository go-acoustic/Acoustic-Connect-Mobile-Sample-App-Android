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

import android.app.Application
import androidx.annotation.DrawableRes
import com.acoustic.connect.android.connectmod.push.ConnectPushConfig
import com.acoustic.connect.android.connectmod.push.PushMode
import com.acoustic.connect.android.connectmod.push.core.MobileServiceType
import com.acoustic.connect.android.connectmod.push.model.Token

/**
 * The push configuration of the manual-mode build (`-PconnectPushMode=manual`): the app's own
 * [AppMessagingService] receives every push and hands Connect's pushes and tokens to `ConnectFcm`,
 * as an app with other push senders does. The SDK's messaging services are turned off in
 * `build.gradle.kts`, and Connect is pinned to FCM, the provider this app has a service for.
 */
object SamplePushConfig {

    fun create(
        application: Application,
        @DrawableRes iconRes: Int,
        onFailure: (Exception) -> Unit,
        onTokenReady: (Token) -> Unit,
        onPermissionResult: (Boolean) -> Unit,
    ): ConnectPushConfig = ConnectPushConfig(
        application = application,
        iconRes = iconRes,
        mode = PushMode.MANUAL,
        strictProvider = MobileServiceType.FCM,
        onFailure = onFailure,
        onTokenReady = onTokenReady,
        onPermissionResult = onPermissionResult,
    )
}
