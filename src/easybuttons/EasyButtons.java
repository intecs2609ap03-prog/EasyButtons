package easybuttons;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.function.Function;

/**
 * 	ボタンと出力用の画面のみを持ったツール作成用ライブラリ
 * 
 */
public class EasyButtons {
	private static final float DEFAULT_FONT_SIZE = 20.f;
	private static final int DEFAULT_HEIGHT = 350;
	private static final int DEFAULT_WIDTH = 300;
	private static final String DEFAULT_TITLE = "EasyButtons";
	
	private JFrame _frame;
	private JPanel _panel;
	private BoxLayout _layout;
	private JTextArea _outputTextArea;
	
	/**
	 * タイトル、幅、高さ、出力窓のフォントサイズすべてを指定して初期化するためのコンストラクタ
	 * 
	 * @param title ウィンドウのタイトル
	 * @param width ウィンドウの幅の初期値
	 * @param height ウィンドウの高さの初期値
	 * @param outputFontSize 出力窓のフォントサイズ
	 */
	public EasyButtons(String title, int width, int height, float outputFontSize) {
		_frame = new JFrame(title);
		_panel = new JPanel();
		_layout = new BoxLayout(_panel, BoxLayout.Y_AXIS);
		_panel.setLayout(_layout);
		_outputTextArea = new JTextArea();
		_outputTextArea.setEditable(false);
		
		var currentFont = _outputTextArea.getFont();
		_outputTextArea.setFont(currentFont.deriveFont(outputFontSize));
		var scrollPane = new JScrollPane(_outputTextArea);
		_panel.add(scrollPane);
		
		_frame.add(_panel);
		_frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		_frame.setSize(width, height);
	}
	
	/**
	 * タイトル、高さ、幅の初期値のみを指定して実体化するためのコンストラクタ
	 * 
	 * @param title ウィンドウのタイトル
	 * @param width ウィンドウの幅の初期値
	 * @param height ウィンドウの高さの初期値
	 */
	public EasyButtons(String title, int width, int height) {
		this(title, width, height, DEFAULT_FONT_SIZE);
	}
	
	/**
	 * タイトルのみを指定して実体化するコンストラクタ
	 * 
	 * @param title ウィンドウのタイトル
	 */
	public EasyButtons(String title) {
		this(title, DEFAULT_WIDTH, DEFAULT_HEIGHT);
	}
	
	/**
	 * すべての引数を自動で初期値で指定して実体化するためのコンストラクタ
	 *
	 */
	public EasyButtons() {
		this(DEFAULT_TITLE);
	}
	
	/**
	 * 処理と実行用ボタンを追加するためのメソッド
	 * 
	 * @param text ボタンの備考文
	 * @param pushedAction ボタンが実行された際実行される関数オブジェクト、引数は現在の出力窓の内容であり戻り値は、次の出力窓の内容である。
	 */
	public void addButton(String text, Function<String, String> pushedAction) {
		var layout = new FlowLayout(FlowLayout.LEFT);
		var panel = new JPanel(layout);
		var button = new JButton("実行");
		var label = new JLabel(text);
		
		var actionListener = (ActionListener) e -> {
			var outputTextAreaText = _outputTextArea.getText();
			var result = pushedAction.apply(outputTextAreaText);
			_outputTextArea.setText(result);
		};
		
		button.addActionListener(actionListener);
		panel.add(button);
		panel.add(label);
		_panel.add(panel);
	}
	
	/**
	 * ウィンドウ起動用メソッド
	 * addButtonメソッドでボタンを追加した後にそのウィンドウを表示する。
	 */
	public void show() {
		_frame.setVisible(true);
	}
}