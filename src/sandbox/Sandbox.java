package sandbox;

import easybuttons.EasyButtons;

public class Sandbox {
	public static void main(String[] args) {
		var t = new EasyButtons();
		t.addButton("ボタン1の解説です。hoge fuga piyo ~~~ ", Sandbox::action1);
		t.addButton("ボタン2の解説です。hoge fuga piyo ~~~ ", Sandbox::action2);
		t.addButton("ボタン3の解説です。hoge fuga piyo ~~~ ", Sandbox::action3);
		t.show();
	}
	
	private static String action1(String arg) {
		return "ボタン1が押されました。";
	}
	
	private static String action2(String arg) {
		return "ボタン2が押されました。";
	}
	
	private static String action3(String arg) {
		return "ボタン3が押されました。";
	}
}
