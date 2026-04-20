package com.example.memo_training.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.memo_training.data.Memo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemoListScreen(
    memos: List<Memo>,
    onMemoClick: (Memo) -> Unit,
    onAddClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("メモ一覧") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = "新規追加")
            }
        }
    ) { padding ->
        if (memos.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("メモがありません")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(memos, key = { it.id }) { memo ->
                    ListItem(
                        headlineContent = { Text(memo.title) },
                        modifier = Modifier.clickable { onMemoClick(memo) }
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}
