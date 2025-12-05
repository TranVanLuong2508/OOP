package lab4;

import java.util.Scanner;

public class Convat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dvat ds[];
		System.out.println("Nhap so dong vat");
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		int c=0;
		ds = new Dvat[n];
		for(int i=0; i<n; i++)
		{
			System.out.println("Ban muon nhap Bo(1) hay De(2) hay Heo(3)");
			c=sc.nextInt();
			if (c==1) ds[i]=new Bo();
			else  if (c==2) ds[i]=new De();
			else if (c==3) ds[i]=new Heo();
			ds[i].nhap();
		}
		for(int i=0; i<n; i++)
		{
			System.out.println("Con vat thu: " + (i+1));
			ds[i].in();
			System.out.println("Tieng keu:");
			ds[i].Keu();
		}
		
	}

}
