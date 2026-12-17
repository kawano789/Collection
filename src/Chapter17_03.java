import java.util.ArrayList;
import common.User;
import common.UserUtil;
public class Chapter17_03 {
    public static void main(String[] args) {	
    	//※ この問題はcommonパッケージのUserUtilクラスをよく読んでから解いてください。
    	// TODO UserUtilクラスのgetUserListメソッドを使用してユーザのリストを取得してください
			ArrayList<User> userList = UserUtil.getUserList();
    	// TODO ユーザのリストから、血液型がA型 のユーザのみ名前、カナ、血液型を出力してください
 
			for (User user : userList) {
				if (user.getBloodType().equals("A")) {
					System.out.println(user.getName() + "," + user.getKana() + "," + user.getBloodType() );
				}
			}
    }
}