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

| パーツ | 役割 |
|---|---|
| `Column` | 子要素を縦に並べる |
| `Row` | 子要素を横に並べる |
| `Box` | 子要素を重ねる・中央揃えなどに使う |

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

---

## 6. リスト操作

### filter（絞り込み）
条件に合う要素だけ残す。

```kotlin
memos.filter { it.title.contains(searchWord) }
```

- `{ }` の中に条件を書く
- `it` は1件ずつ渡ってくる要素
- `contains` は部分一致チェック（`==` は完全一致）

### sortedBy（並び替え）
指定したキーで昇順に並び替える。

```kotlin
memos.sortedBy { it.title }
```

### 派生値（Stateから計算される値）
`State` が変わると自動で再計算される。`remember` 不要。

```kotlin
val filteredMemos = memos.filter { it.title.contains(searchWord) }
```

---

## 7. ラムダ式の型宣言パターン

```kotlin
() -> Unit           // 引数なし・戻り値なし
(String) -> Unit     // String を受け取る・戻り値なし
(Memo) -> Unit       // Memo を受け取る・戻り値なし
```

- `Unit` = 戻り値なし（Javaの `void` と同じ）
- 呼び出し側ではラムダ `{ ... }` として渡す

---

## 8. 文字列テンプレート

```kotlin
Text("文字数：${content.length}")
```

- `${}` の中に式を書ける
- 単純な変数なら `$変数名` でも書ける
