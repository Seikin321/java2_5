package java2_5;
import java.util.Random;
import java.util.Scanner;

public class Exp5_3 {


	public static void main(String[] args) {
		Random ran = new Random();
		System.out.println("サイコロを振りますか?(y/n):");
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		if(str.equals("y")) {
			int num = ran.nextInt(6)+1;
			System.out.println("出た目は" + num + "です");
		}else if(str.equals("n")) {
			System.out.println("サイコロを振らずに終了します");
			return;
		}else {
			System.out.println("yかnを入力してください");
		}
	}
Scanner close;
}
