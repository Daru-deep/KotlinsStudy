package com.example.memo_training

import androidx.compose.runtime.mutableStateOf
import com.example.memo_training.data.Memo
import com.example.memo_training.storage.MemoStorage
import kotlin.collections.map
import kotlin.collections.maxOfOrNull
import kotlin.collections.plus

class MemoViewModel(private  val storage: MemoStorage) {

        var memos = mutableStateOf(storage.load())
        var searchWord = mutableStateOf("")
        var isSorted = mutableStateOf(false)
        val filtered get() = memos.value.filter {memo ->memo.title.contains(searchWord.value) }
        val filteredMemos get() = if (isSorted.value) filtered.sortedBy {it.title} else filtered

    private fun save(){
        storage.save(memos.value)
    }

    fun add(title: String,content: String){
            val newId = (memos.value.maxOfOrNull { it.id } ?: 0L) + 1L
            memos.value = memos.value + Memo(newId, title, content)
            save()
    }

    fun update(id: Long,title: String , content: String){
        memos.value = memos.value.map { if (it.id == id) it.copy(title = title, content = content) else it }
        save()
    }

    fun delete(id: Long){
        memos.value = memos.value.filter {it.id != id}
        save()
    }

}