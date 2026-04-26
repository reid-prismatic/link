//@file:Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
@file:OptIn(ExperimentalForeignApi::class)

package com.lightweave.link.storage

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.refTo
import platform.Foundation.NSFileManager
import platform.Foundation.NSURL
import platform.posix.fclose
import platform.posix.fopen
import platform.posix.fwrite

// Shared container: App Group "group.com.lightweave.link"
// Path inside container: firebase/<filename>
//
// containerURLForSecurityApplicationGroupIdentifier returns nil when the App Group
// entitlement is missing or the Simulator group is not configured — every
// operation here is a safe no-op in that case.
actual class SharedFolder actual constructor() {

    actual fun write(filename: String, bytes: ByteArray) {
        val url = resolvedUrl(filename) ?: return
        val path = url.path ?: return

        // Ensure intermediate directories exist (e.g. firebase/ravel/).
        url.URLByDeletingLastPathComponent?.let { parentDir ->
            NSFileManager.defaultManager.createDirectoryAtURL(
                url = parentDir,
                withIntermediateDirectories = true,
                attributes = null,
                error = null,
            )
        }

        // POSIX fwrite avoids the NSData constructor/factory API whose Kotlin/Native
        // 2.x bindings differ significantly across SDK versions.
        // fwrite's first parameter is CValuesRef<*>?, which ByteArray.refTo() satisfies.
        val file = fopen(path, "wb") ?: return
        try {
            if (bytes.isNotEmpty()) {
                fwrite(bytes.refTo(0), 1uL, bytes.size.toULong(), file)
            }
        } finally {
            fclose(file)
        }
    }

    actual fun delete(filename: String) {
        val url = resolvedUrl(filename) ?: return
        val path = url.path ?: return
        if (NSFileManager.defaultManager.fileExistsAtPath(path)) {
            NSFileManager.defaultManager.removeItemAtURL(url, error = null)
        }
    }

    actual fun exists(filename: String): Boolean {
        val path = resolvedUrl(filename)?.path ?: return false
        return NSFileManager.defaultManager.fileExistsAtPath(path)
    }

    private fun resolvedUrl(filename: String): NSURL? =
        NSFileManager.defaultManager
            .containerURLForSecurityApplicationGroupIdentifier("group.com.lightweave.link")
            ?.URLByAppendingPathComponent("firebase/$filename")
}
