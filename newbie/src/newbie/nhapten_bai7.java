package newbie;

import java.util.Scanner;

public class nhapten_bai7 {
	
//	private static String tach_ten(String hovaten) {
//		int vt = hovaten.lastIndexOf(" ");
//		String ten ="";
//		ten = hovaten.substring(vt+1);
//		return ten;
//	}
	private static void tach_ten(String hovaten) {
		int vt = hovaten.lastIndexOf(" ");
		System.out.println("Phần tên là: " + hovaten.substring(vt+1)); 
	}
	
	public static void main(String[] args) {
		String ho_ten;
		Scanner sc = new Scanner(System.in);
		ho_ten = sc.nextLine();
		System.out.println(ho_ten);
		//Scanner sc = new Scanner(System.in);
//		String ten = "";
//		ten = tach_ten(ho_ten);
//		System.out.println("Phần tên là: "+ten);
		
		tach_ten(ho_ten);
	}
}
