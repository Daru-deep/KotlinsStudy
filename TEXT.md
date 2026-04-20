# Kotlin / Jetpack Compose 学習メモ

---

## 1. 状態管理の基本

### mutableStateOf
値が変わると画面が再描画される「状態の箱」。

```kotlin
var isError by remember { mutableStateOf(false) }
```

- `mutableStateOf(初期値)` で箱を作る
- 値が変わると Compose が自動で再描画する
- 普通の変数では画面は変わらない

### remember
再描画をまたいで値を保持する。

```kotlin
var title by remember { mutableStateOf("") }
```

- `remember` がないと再描画のたびに初期値に戻る
- `remember` があると値が保持される

### by（プロパティ委譲）
`.value` を省略して直接読み書きできる記法。今はおまじないとして覚えてOK。

```kotlin
// by あり → 直接代入できる
var isError by remember { mutableStateOf(false) }
isError = true

// by なし → .value が必要
var isError = remember { mutableStateOf(false) }
isError.value = true
```

---

## 2. コールバック

### 関数を引数として渡す
`() -> Unit` は「引数なし・戻り値なしの関数」を表す型。

```kotlin
fun MemoListScreen(
    onAddClick: () -> Unit   // 関数を受け取る
)

// 呼び出し側
MemoListScreen(
    onAddClick = { screen = Screen.Edit(null) }  // 関数を渡す
)
```

### onValueChange
テキストフィールドで文字が入力されるたびに呼ばれる。

```kotlin
OutlinedTextField(
    value = title,
    onValueChange = { title = it }  // it = 入力された文字列
)
```

---

## 3. 条件分岐と表示制御

### バリデーション
```kotlin
Button(
    onClick = {
        if (title.isNotEmpty()) {
            onSave(title, content)
        } else {
            isError = true
        }
    }
)
```

### 条件付きUI表示
```kotlin
if (isError) {
    Text("タイトルが入力されていません")
}
```

---

## 4. Jetpack Compose の主要パーツ

| パーツ | 役割 |
|---|---|
| `Scaffold` | 画面の骨格（TopBar・FABなど） |
| `TopAppBar` | 上部バー |
| `OutlinedTextField` | テキスト入力欄 |
| `Button` | ボタン |
| `FloatingActionButton` | 右下の丸ボタン（FAB） |
| `LazyColumn` | スクロール可能なリスト |
| `Text` | テキスト表示 |

これらは **Jetpack Compose Material3** ライブラリが提供している。`build.gradle.kts` に依存関係を追加することで使える。

---

## 5. 画面遷移の仕組み

```kotlin
sealed class Screen {
    object List : Screen()
    data class Edit(val memo: Memo?) : Screen()
}

var screen by remember { mutableStateOf<Screen>(Screen.List) }

when (screen) {
    is Screen.List -> MemoListScreen(...)
    is Screen.Edit -> MemoEditScreen(...)
}
```

- `screen` の値を書き換えると `mutableStateOf` が Compose に通知
- `when` で現在の画面を切り替えて再描画
