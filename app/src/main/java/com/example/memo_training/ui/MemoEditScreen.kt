package com.example.memo_training.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.memo_training.data.Memo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemoEditScreen(
    memo: Memo?,
    onSave: (title: String, content: String) -> Unit,
    onDelete: (() -> Unit)?,
    onBack: () -> Unit
) {
    var title by remember { mutableStateOf(memo?.title ?: "") }
    var content by remember { mutableStateOf(memo?.content ?: "") }
    var isError by remember { mutableStateOf(false)}
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (memo == null) "新規メモ" else "メモを編集") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "戻る")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedTextField(
                value = title,
                onValueChange = { title = it
                                isError = false },
                label = { Text("タイトル") },
                isError = isError,

                modifier = Modifier.fillMaxWidth()
            )
            if(isError){
                Text("タイトルが入力されていません",
                    color = MaterialTheme.colorScheme.error)
            }
            Text("文字数${content.length}")
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("本文") },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                maxLines = Int.MAX_VALUE

            )

            Button(
                onClick = {
                    if(title.isNotEmpty())
                    {
                        onSave(title, content)
                    }
                    else
                    {
                        isError = true
                    }
                          },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("保存")
            }
            if (onDelete != null) {
                OutlinedButton(
                    onClick = onDelete,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("削除")
                }
            }
        }
    }
}
