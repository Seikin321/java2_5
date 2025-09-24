package java2_5;

public class java5_2 {

	public static void main(String[] args) {
		int sum = 0;
		int num;
		if(args.length < 3) {
			System.out.println("整数を３つ指定してください");
			System.out.println("プログラムを終了します");
			return;
		}
		for(int i = 0;i<args.length;i++) {
			num = Integer.parseInt(args[i]);
			sum += num;
		}
		System.out.println("合計" + sum);
	}

}
