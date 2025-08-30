package com.project.composepagination

interface Paginator<Key, Item> {
    suspend fun loadNextItems()
    fun reset()
}