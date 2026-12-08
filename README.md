# EasyButtons

[リファレンス](https://intecs2609ap03-prog.github.io/EasyButtons/)

ボタンと出力用テキストエリアのみを備えた、シンプルなSwingベースのツール作成用Javaライブラリです。  
小さな検証ツールや学習用・簡易ユーティリティのGUIを素早く組み立てることを目的としています。

![image](./etc/image.png)

## 特徴

- **最小構成のUI：** スクロール可能な読み取り専用テキストエリアと、ラベル付きの「実行」ボタンを縦方向に並べるシンプルな画面構成
- **関数型で処理を記述：** ボタン押下時の処理を `Function<String, String>` で渡すだけで、現在の出力内容を受け取り次の出力内容へ更新可能
- **柔軟なコンストラクタ：** タイトル、ウィンドウサイズ、出力フォントサイズを用途に応じて省略可能

## 必要環境

- Java 10 以降（ローカル変数型推論 `var` を使用）

## 使い方

### 1. 最小構成の例

```java
package app;

import easybuttons.EasyButtons;

public class App {
    public static void main(String[] args) {
		var t = new EasyButtons(); 
		t.addButton("ボタン1の解説です。hoge fuga piyo ~~~ ", Sandbox::action1);
		t.addButton("ボタン2の解説です。hoge fuga piyo ~~~ ", Sandbox::action2);
		t.addButton("ボタン3の解説です。hoge fuga piyo ~~~ ", Sandbox::action3);
		t.show();
	}
	
	private static String action1(String arg) { //引数は現在の出力窓
		return "ボタン1が押されました。"; //戻り値が出力窓に表示される
	}
	
	private static String action2(String arg) { //引数は現在の出力窓
		return "ボタン2が押されました。"; //戻り値が出力窓に表示される
	}
	
	private static String action3(String arg) { //引数は現在の出力窓
		return "ボタン3が押されました。"; //戻り値が出力窓に表示される
	}
}
```
