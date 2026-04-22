package com.example.memo_training.ui

import android.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import com.example.memo_training.data.Memo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemoListScreen(
    memos: List<Memo>,
    onMemoClick: (Memo) -> Unit,
    onAddClick: () -> Unit,
    onSearchWordChange: (String) -> Unit,
    searchWord: String,
    isSorted: Boolean,
    onSortedChange:() -> Unit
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
        Column(modifier = Modifier.padding(padding),) {
                Column() {
                OutlinedTextField(
                    value = searchWord,
                    onValueChange = onSearchWordChange,
                    label = { Text("検索") },
                    modifier = Modifier
                        .fillMaxWidth()
                )
                OutlinedButton(
                    onClick = onSortedChange,
                    shape = RectangleShape,
                    modifier = Modifier.fillMaxWidth()
                ){
                    Text(if(isSorted)"解除" else "並び替え")



                }
                    }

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
                LazyColumn() {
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
}
