package newbie;

import java.util.Scanner;

public class DaySo {
	static int ds[];
	static int n;
	public static void nhap() {
		Scanner scanner =  new Scanner(System.in);
//		System.out.println("Nhập số phần tử: ");
		n = scanner.nextInt();
//		System.out.println("Nhập số phần tử: ");
		ds = new int[n];
		for(int i=0; i<n; i++)
		{
			ds[i] = scanner.nextInt();
		}
	}
	public static void in() {
		for(int e:ds)
			System.out.print(e + ", ");
		System.out.println();
	}
	public static int dem(int x) {
		int c=0;
		for(int i=0; i<n; i++)
			if(ds[i] == x) c++;
		return c;
	}
	public static void sapxep() {
		for(int i=0; i< n-1; i++)
			for(int j=i; j<n; j++)
			{
				if(ds[i] > ds[j])
				{
					int tmp = ds[i];
					ds[i] = ds[j];
					ds[j] = tmp;
				}
			}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		nhap();
		int x;
		Scanner sc = new Scanner(System.in);
		x = sc.nextInt();
		System.out.println("Có "+dem(x)+" phần tử "+x+" trong danh sách");
		sapxep();
		in();
	}

}
