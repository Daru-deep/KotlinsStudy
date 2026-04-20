package com.example.memo_training

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.memo_training.data.Memo
import com.example.memo_training.storage.MemoStorage
import com.example.memo_training.ui.MemoEditScreen
import com.example.memo_training.ui.MemoListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val storage = MemoStorage(this)
        setContent {
            MaterialTheme {
                MemoApp(storage)
            }
        }
    }
}

sealed class Screen {
    object List : Screen()
    data class Edit(val memo: Memo?) : Screen()
}

@Composable
fun MemoApp(storage: MemoStorage) {
    var memos by remember { mutableStateOf(storage.load()) }
    var screen by remember { mutableStateOf<Screen>(Screen.List) }

    when (val s = screen) {
        is Screen.List -> MemoListScreen(
            memos = memos,
            onMemoClick = { screen = Screen.Edit(it) },
            onAddClick = { screen = Screen.Edit(null) }
        )
        is Screen.Edit -> MemoEditScreen(
            memo = s.memo,
            onSave = { title, content ->
                memos = if (s.memo == null) {
                    val newId = (memos.maxOfOrNull { it.id } ?: 0L) + 1L
                    memos + Memo(newId, title, content)
                } else {
                    memos.map { if (it.id == s.memo.id) it.copy(title = title, content = content) else it }
                }
                storage.save(memos)
                screen = Screen.List
            },
            onDelete = if (s.memo != null) ({
                memos = memos.filter { it.id != s.memo.id }
                storage.save(memos)
                screen = Screen.List
            }) else null,
            onBack = { screen = Screen.List }
        )
    }
}
