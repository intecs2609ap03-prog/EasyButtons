# EasyButtons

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
package easybuttons;

public class SampleApp {
    public static void main(String[] args) {
        EasyButtons app = new EasyButtons("サンプルツール");

        app.addButton("挨拶を表示する", currentText -> {
            if (currentText.isEmpty()) {
                return "こんにちは！";
            }
            return currentText + "\nこんにちは！";
        });

        app.addButton("クリア", currentText -> "");

        app.show();
    }
}