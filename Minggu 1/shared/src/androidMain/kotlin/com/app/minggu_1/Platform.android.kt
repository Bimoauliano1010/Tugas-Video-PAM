package com.app.minggu_1

import android.os.Build

actual fun getPlatform(): String = "Android ${Build.VERSION.SDK_INT}"