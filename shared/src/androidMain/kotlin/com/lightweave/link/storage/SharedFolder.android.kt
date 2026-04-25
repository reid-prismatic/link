package com.lightweave.link.storage

import android.os.Environment
import java.io.File

// Shared path: <ExternalDocuments>/LightWeave/firebase/<filename>
// Requires WRITE_EXTERNAL_STORAGE in the host app's AndroidManifest.xml.
// On API 30+ (Android 11), also declare android:requestLegacyExternalStorage="true"
// or request MANAGE_EXTERNAL_STORAGE for unrestricted access.
// Target apps need READ_EXTERNAL_STORAGE to read these files.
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

    private fun sharedFile(filename: String): File {
        val base = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)
        return File(base, "LightWeave/firebase/$filename")
    }
}
