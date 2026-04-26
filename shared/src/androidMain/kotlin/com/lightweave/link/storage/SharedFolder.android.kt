package com.lightweave.link.storage

import java.io.File

// Files are stored in:  <filesDir>/shared_firebase/<filename>
// Exposed to other LightWeave apps via FileProvider at:
//   content://com.lightweave.link.fileprovider/shared_firebase/<filename>
// No storage permissions required — FileProvider grants per-URI access.
actual class SharedFolder actual constructor() {

    private val context
        get() = requireNotNull(ApplicationContextHolder.context) {
            "ApplicationContextHolder.init(context) must be called before SharedFolder is used"
        }

    actual fun write(filename: String, bytes: ByteArray) {
        val file = sharedFile(filename)
        file.parentFile?.mkdirs()
        file.writeBytes(bytes)
    }

    actual fun delete(filename: String) {
        val file = sharedFile(filename)
        if (file.exists()) file.delete()
    }

    actual fun exists(filename: String): Boolean = sharedFile(filename).exists()

    private fun sharedFile(filename: String): File =
        File(context.filesDir, "shared_firebase/$filename")
}
