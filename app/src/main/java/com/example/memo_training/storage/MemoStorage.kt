package com.example.memo_training.storage

import android.content.Context
import com.example.memo_training.data.Memo
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MemoStorage(private val context: Context) {

    private val fileName = "memos.json"
    private val gson = Gson()

    fun load(): List<Memo> {
        val file = context.getFileStreamPath(fileName)
        if (!file.exists()) return emptyList()
        val json = context.openFileInput(fileName).bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<Memo>>() {}.type
        return gson.fromJson(json, type) ?: emptyList()
    }

    fun save(memos: List<Memo>) {
        val json = gson.toJson(memos)
        context.openFileOutput(fileName, Context.MODE_PRIVATE).use {
            it.write(json.toByteArray())
        }
    }
}
