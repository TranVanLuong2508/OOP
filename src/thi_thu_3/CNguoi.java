package thi_thu_3;

import java.util.Scanner;

public class CNguoi {
	private String id, hten, ngay;
	private  char phai;
	public CNguoi()
	{
		id = new String();
		ngay = new String();
		hten = new String();
	    phai = 'n';
	}
	public CNguoi(CNguoi c)
	{
		hten= new String(c.hten);
		ngay=new String(c.ngay);
		id= new String(c.id);
		phai=c.phai;
	}
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap passport hay CMND: ");
		id=sc.nextLine();
		System.out.println("Nhap ho va ten:");
		hten=sc.nextLine();
		System.out.println("Nhap ngay/thang/nam sinh(DD/MM/YYYY) : ");
		ngay=sc.nextLine();
		System.out.println("Nhap phai Nam(M) hay Nu(F): ");
		phai=sc.next().charAt(0);
	}
	public void in()
	{
		System.out.println("So passport hay CMND: " + id);
		System.out.println("Ho va ten cau thu: " + hten);
		System.out.println("Ngay thang nam sinh: " + ngay);
		if(phai=='F') System.out.println("Gioi tinh: Nu" );
		else if (phai=='M') System.out.println("Gioi tinh: Nam");
	}
	public long tinhLuong(){
		return -1;
	}
	public static void main(String args[])
	{
		CNguoi c1 = new CNguoi();
		c1.nhap();
		CNguoi c2= new CNguoi(c1);
		c2.in();
	}
	public String getName()
	{
		return hten;
	}
	public int gettuoi()
	{
		int t= 2024 - Integer.parseInt(ngay.substring(ngay.lastIndexOf('/')+1)) ;
		return t;
	}
	public String getmua()
	{
		return "";
	}
	public String getclbo()
	{
		return "";
	}
	public long getbthang()
	{
		return 0L;
	}
}
