import java.util.Scanner;

public class CheckAlcApp {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		DrinkServiceCheck drinkCheck = new DrinkServiceCheck();
		
		String title = drinkCheck.printTitle();
		System.out.println(title);
		
		System.out.println("生まれた西暦を入力してください");
		int year = scanner.nextInt();
		String a = scanner.nextLine();
		
		int age = drinkCheck.ageCalc(year);
		System.out.println("今年は"+ age + "歳になる年です");
		
		System.out.println("本日運転をしているか回答してください");
		System.out.println("はい(yes) または いいえ(no)");
		
		String driver = scanner.nextLine();
		boolean alcServe = drinkCheck.lastCheck(age, driver);
		
		if(alcServe == true) {
			System.out.println("アルコール飲料の提供ができます");
		}else {
			System.out.println("ソフトドリンクのみ提供ができます");
		}
		
		scanner.close();
	}

}
