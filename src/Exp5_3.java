import java.util.Random;
import java.util.Scanner;

public class Exp5_3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random ran = new Random();
		
		System.out.println("サイコロを振りますか？");
		System.out.println("振る(Y)/振らない(N)");
		
		while (true) {
			String ans = sc.nextLine();
			if (ans.equals("Y") || ans.equals("y")) {
				int randomValue = ran.nextInt(6)+1;
				System.out.println("出た目は" + randomValue + "です");
			}else if(ans.equals("N") || ans.equals("n")) {
				System.out.println("サイコロを振らずに終了します");
				break;
			}else {
				System.out.println("YかNを入力してください");
			}
		}
		sc.close();
	}

}
