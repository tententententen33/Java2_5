public class Exp5_2 {
	public static void main(String[] args) {
		int num = 0;
		if (args.length < 3) {
			System.out.println("整数を3つ指定してください");
			System.out.println("プログラムを終了します");
			return;
		}
		for (int i = 0; i < args.length; i++ ) {
		num = Integer.parseInt(args[i]);
		num += num;
		}
		System.out.println(num);	
	}
}