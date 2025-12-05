package lab4;

import java.util.Scanner;

public abstract  class Dvat {
	private String giong, mau;
	private Float  cannang;
	public abstract   void Keu();
	public Dvat()
	{
		giong = new String();
		mau = new String();;
		cannang = 0.0f;
	}
	public Dvat( Dvat d)
	{ 
		giong=d.giong;
		cannang=d.cannang;
		mau=d.mau;
	}
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap ten giong:");
		giong=sc.nextLine();
		System.out.println("Nhap mau long:");
		mau=sc.nextLine();
		System.out.println("Nhap can nang:");
		cannang=sc.nextFloat();
	}
	public void in()
	{
		System.out.println("giong: " + giong);
		System.out.println("mau long:" + mau);
		System.out.println("can nang:" + cannang);
	}
	
}
