package com.lightweave.link.storage

import android.content.Context

object ApplicationContextHolder {
    var context: Context? = null

    fun init(context: Context) {
        this.context = context.applicationContext
    }
}
