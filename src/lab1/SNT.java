package lab1;

import java.util.Scanner;

public class SNT {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=2; i<=Math.sqrt(n);i++)
		{
			if(n%i==0) System.out.println("n khong la so nguyen to");
		}
		System.out.println("n la so nguyen to");
		String nt = Integer.toBinaryString(n);
		System.out.println("Dang nhi phan cua n:"+nt);
	}
}
