import java.util.Random;
import java.util.Scanner;

public class Exp5_3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Random rand = new Random();
		
		System.out.println("サイコロを振りますか？");
		System.out.println("振る(Y)／振らない(N)");
		String input = scanner.nextLine();
		
		if(input.equals("Y")) {
			int dice = rand.nextInt(6) + 1;
			System.out.println("出た目は：" + dice);
		}else if(input.equals("N")) {
			System.out.println("ゲームを終了します。");
		}else {
			System.out.println("YかNを入力してください。");
		}
		
		scanner.close();
	}

}
