package lab5;

import java.util.Scanner;

public class ChiTiet {
	private int sluong;
	private int dongia;
	private HangHoa h;
	public ChiTiet()
	{
		sluong=0;
		dongia=0;
		h = new HangHoa();
	}
	public ChiTiet(ChiTiet ct)
	{
		sluong=ct.sluong;
		dongia=ct.dongia;
		h= new HangHoa(ct.h);
	}
	public void nhap()
	{
		h.nhap();
		System.out.println("\nNhap Chi tiet hang hoa:");
		Scanner sc = new Scanner(System.in);
		sc.nextLine();
		System.out.println("\nNhap so luong hang hoa:");
		sluong=sc.nextInt();
		System.out.println("\nNhap don gia:");
		dongia=sc.nextInt();
	}
	public void in()
	{
		h.in();
		System.out.println(", so luong: " + sluong + ", don gia: " + dongia);
	}
	public String toString()
	{
		return h.toString() + (", so luong: " + sluong + ", don gia: " + dongia);

	}
	public int ttien()
	{
		return sluong*dongia;
	}
}