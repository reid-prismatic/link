package com.lightweave.link.storage

import java.io.File

actual class SharedFolder actual constructor() {

    actual fun write(filename: String, bytes: ByteArray) {
        val file = sharedFile(filename)
        file.parentFile?.mkdirs()
        file.writeBytes(bytes)
    }

    actual fun delete(filename: String) {
        sharedFile(filename).delete()
    }

    actual fun exists(filename: String): Boolean = sharedFile(filename).exists()

    private fun sharedFile(filename: String): File =
        File(System.getProperty("user.home"), ".lightweave/firebase/$filename")
}
