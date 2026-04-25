package com.lightweave.link.storage

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import platform.Foundation.NSData
import platform.Foundation.NSFileManager
import platform.Foundation.NSURL

// Shared container: App Group "group.com.lightweave.link"
// The entitlement must be added to the app target in Xcode, and the same
// group ID must be configured in all LightWeave app targets that need access.
@OptIn(ExperimentalForeignApi::class)
actual class SharedFolder actual constructor() {

    actual fun write(filename: String, bytes: ByteArray) {
        val url = sharedUrl(filename) ?: return
        url.URLByDeletingLastPathComponent?.let { dir ->
            NSFileManager.defaultManager.createDirectoryAtURL(
                url = dir,
                withIntermediateDirectories = true,
                attributes = null,
                error = null
            )
        }
        bytes.toNSData().writeToURL(url, atomically = true)
    }

    actual fun delete(filename: String) {
        val url = sharedUrl(filename) ?: return
        NSFileManager.defaultManager.removeItemAtURL(url, error = null)
    }

    actual fun exists(filename: String): Boolean {
        val path = sharedUrl(filename)?.path ?: return false
        return NSFileManager.defaultManager.fileExistsAtPath(path)
    }

    private fun sharedUrl(filename: String): NSURL? =
        NSFileManager.defaultManager
            .containerURLForSecurityApplicationGroupIdentifier("group.com.lightweave.link")
            ?.URLByAppendingPathComponent("firebase/$filename")
}

@OptIn(ExperimentalForeignApi::class)
private fun ByteArray.toNSData(): NSData {
    if (isEmpty()) return NSData()
    return usePinned { pinned ->
        NSData.create(bytes = pinned.addressOf(0), length = size.toULong())
    }
}
