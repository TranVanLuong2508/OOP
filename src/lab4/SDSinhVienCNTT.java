package lab4;

import java.util.Scanner;

public class SDSinhVienCNTT {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Nhap so sinh vien n:");
		int n=sc.nextInt();
		SinhVienCNTT ds[];
		ds= new SinhVienCNTT[n];
		for(int i=0; i<n; i++)
		{
			ds[i]= new SinhVienCNTT();
		}
		for(int i=0; i<n; i++)
		{
			System.out.println("Nhap thong tin sinh vien thu " + (i+1));
			ds[i].nhap();
		}
		System.out.println("Nhap email sinh vien can tim");
		String searchemail=sc.nextLine();
		int i;
		for(i=0; i<n; i++)
		{
			if(ds[i].getEmail().equals(searchemail)) break;
		}
		if(i==n) System.out.println("Sinh vien can tim khong ton tai");
		else ds[i].in();
	}

}
