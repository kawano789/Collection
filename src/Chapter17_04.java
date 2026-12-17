import common.FoodUtil;
import common.Food;
import java.util.ArrayList;
import java.util.Collections;

public class Chapter17_04 {
	public static void main(String[] args) {
		// TODO FoodUtillクラスのgetFoodListメソッドを使用して料理一覧を取得してください
		ArrayList<Food> list = FoodUtil.getFoodList();
		/*
		 * TODO 料理一覧の中からランダムに3品選んで、
		 * 選んだ料理名3つと合計の値段を出力してください。
		 * ※ 同じ料理が2回以上表示されてはいけません
		 * 例）
		 * 焼きそば
		 * カレー
		 * ナポリタン
		 * 合計金額は1650円です
		 */
		Collections.shuffle(list);

		int sum = 0;
		for (int i = 0; i < 3; i++) {
			System.out.println(list.get(i));
			sum += list.get(i).getPrice();
		}

		System.out.println(sum);

	}
}