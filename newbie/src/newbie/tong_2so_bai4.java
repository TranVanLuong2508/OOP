package newbie;

import java.util.Scanner;

public class tong_2so_bai4 {

	public static void main(String[] args) {
		int a,b;
		Scanner sc = new Scanner(System.in);
		try {
			a = sc.nextInt();
			b = sc.nextInt();
			System.out.println(a+b);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Không đúng định dạng mời bạn nhập lại!");
		}

	}

}
