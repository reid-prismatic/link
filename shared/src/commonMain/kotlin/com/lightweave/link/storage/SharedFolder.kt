package com.lightweave.link.storage

expect class SharedFolder() {
    fun write(filename: String, bytes: ByteArray)
    fun delete(filename: String)
    fun exists(filename: String): Boolean
}
