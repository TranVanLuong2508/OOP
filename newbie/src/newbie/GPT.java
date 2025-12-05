package newbie;

import java.util.Scanner;

public class GPT {
	public static void gptb1(int a, int b) {
		if(a == 0) {
			if(b==0) System.out.println("Vô số nghiệm");
			else System.out.println("Vô nghiệm");
		}
		else {
			System.out.println("Nghiệm của phương trình x = "+(-b)/a*1.0);
		}
	}
	public static void gptb2(int a, int b, int c) {
		if(a==0)
		{
			gptb1(b, c);
		}else {
			double delta = Math.pow(b,2) - 4*a*c;
			if(delta < 0) System.out.println("Vô nghiệm");
			else if (delta == 0) {
				System.out.println("Nghiêm kép x = " + (-b/(2*a*1.0)));
			}else {
				System.out.println("x1 = "+ (-b + Math.sqrt(delta))/(2*a*1.0) + "; x2 = "+ (-b - Math.sqrt(delta))/(2*a*1.0));
				System.out.println("Hai nghiệm phân biệt:");
			}
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a,b,c;
		Scanner scanner = new Scanner(System.in);
		a = scanner.nextInt();
		b = scanner.nextInt();
		c = scanner.nextInt();
		gptb2(a, b, c);
	}

}
