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
import com.acoustic.connect.android.connectmod.push.model.Token

/**
 * The push configuration of the default build: automatic push mode, in which the SDK's own
 * messaging service receives every push of the app.
 *
 * Build with `-PconnectPushMode=manual` for the manual-mode variant in `src/pushManual`.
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
        onFailure = onFailure,
        onTokenReady = onTokenReady,
        onPermissionResult = onPermissionResult,
    )
}
