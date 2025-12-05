package lab4;

import java.util.Scanner;

import lab2.Diem;

public class DiemM extends Diem {
	private String mau;
	public DiemM()
	{
		super();
		mau = new String();
	}
	public DiemM(int x1, int y1, String dm)
	{
		super(x1,y1);
		mau=new String(dm);
	}
	public DiemM(DiemM d)
	{
		super((Diem) d);
		mau= new String(d.mau);
	}
	public void nhapDiemM()
	{
		super.nhapDiem();
		Scanner sc=new Scanner(System.in);
		mau=sc.nextLine();
	}
	public void hienThi()
	{
		super.hienThi();
		System.out.println("voi mau: " + mau);
	}
	public String toString()
	{
		return super.toString() + ("Voi mau: " + mau);
	}
	public String layM()
	{
		return mau;
	}
	public void ganM(String newColor)
	{
		mau=new String(newColor);
	}
}
