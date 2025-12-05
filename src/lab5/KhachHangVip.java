package lab5;

import java.util.Scanner;

public class KhachHangVip extends KhachHang{
	private float tilegiam;
	private MyDate ngaythanhVip;
	public KhachHangVip()
	{
		super();
		tilegiam=0.0f;
		ngaythanhVip=new MyDate();
	}
	public KhachHangVip(KhachHangVip khv)
	{
		super((KhachHang) khv);
		Scanner sc = new Scanner(System.in);
		tilegiam=khv.tilegiam;
		ngaythanhVip= new MyDate(khv.ngaythanhVip);
	}
	public void in()
	{
		super.in();
		System.out.println("\nTi le giam gia VIP la: " + tilegiam);
		System.out.println("Ngay thanh VIP: " + ngaythanhVip);
	}
	public void nhap()
	{
		super.nhap();
		System.out.println("\nNhap ti le giam gia danh cho khach hang VIP");
		Scanner sc = new Scanner(System.in);
		tilegiam=sc.nextFloat();
		System.out.println("\nNhap ngay tro thanh VIP");
		ngaythanhVip.nhap();
	}
	public String toString()
	{
		return super.toString() + ("\nTi le giam gia cho khach hang Vip la: " + tilegiam + "\nNgay thanh VIP: " + ngaythanhVip );
	}
	public float getTilegiam()
	{
		return tilegiam;
	}
}
