package thi_thu_1;

import java.util.Scanner;

public class GDich {
    private  int mgd;
	private String hten;
	private String ngay;
	private boolean tthai;
	//ham xay dung ko doi so
	public GDich()
	{
		mgd=0;
		hten=new String();
		ngay=new String();
		tthai=true;
	}
	//ham xay dung sao chep
	public GDich(GDich d)
	{	
		mgd=d.mgd;
		hten=new String(d.hten);
		ngay=new String(d.ngay);
		tthai=d.tthai;
	}
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap ma giao dich:\n");
		mgd=sc.nextInt();
		//sc.nextLine();
		sc.nextLine();//xoa khoang trang
		System.out.println("Nhap ho ten nguoi giao dich:\n");
		hten=sc.nextLine();
		System.out.println("Nhap ngay giao dich:\n");
		ngay=sc.nextLine();
		System.out.println("Nhap trang thai giao dich\n");
		tthai=sc.nextBoolean();
	}
	//ham in
	public void in()
	{
		System.out.println("Ma So giao dich:" + mgd);
		System.out.println("Ho ten nguoi giao dich: " + hten);
		System.out.println("Ngay giao dich: " + ngay);
		System.out.println("Trang thai giao dich:" + tthai);
	}
	public int getmgd()
	{
		return mgd;
	}
	public String gethten()
	{
		return hten;
	}
	public boolean gettthai()
	{
		return tthai;
	}
	public static void main(String args[])
	{
		GDich gd1= new GDich();
		gd1.nhap();
		gd1.in();
		System.out.println("\nThong tin giao dich gd2:");
		GDich gd2 = new GDich(gd1);
		gd2.in();
	}
	public float thanhTien() {
		return -1.0f;
	}
	public String getThangNam()
	{
		return ngay.substring(ngay.indexOf('/')+1);
	}
	public int getsoluong()
	{
		return 0;
	}
}
