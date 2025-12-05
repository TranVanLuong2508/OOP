//MSSV: B2203510    Tran Van Luong
//May 27, stt27, p204, de 02
package xe_dongco;

import java.util.Scanner;

public class DCo {
	private String ten,ngay;
	private float dtich;
	public DCo()
	{
		ten=new String();
		dtich=0.0f;
		ngay = new String();
	}
	public DCo(DCo c)
	{
		ten = new String(c.ten);
		dtich=c.dtich;
		ngay= new String(c.ngay);
	}
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap Ten dong co:");
		ten=sc.nextLine();
		System.out.println("Nhap dung tich dong co: ");
		dtich=sc.nextLong();
		sc.nextLine();
		System.out.println("Nhap ngay san xuat (DD/MM/YYYY): ");
		ngay=sc.nextLine();
	}
	public void in()
	{
		System.out.println("Ten dong co: "+ ten);
		System.out.println("Dung tich dong co: "+ dtich);
		System.out.println("Ngay san xuat: "+ngay);
	}
	public  String getngay()
	{
		return ngay;
	}
	public String getloai()
	{
		return ten;
	}
	public int getnam()
	{
		return Integer.parseInt(ngay.substring(ngay.lastIndexOf('/')+1));
	}
	public int getthang()
	{
		return Integer.parseInt(ngay.substring(ngay.indexOf('/')+1, ngay.lastIndexOf('/')));
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DCo d1 = new DCo();
		System.out.println("Nhap thong tin dong co d1:");
		d1.nhap();
		System.out.println("Thong tin dong co d1:");
		d1.in();
		DCo d2= new DCo(d1);
		System.out.println("Thong tin dong co d2 sao chep tu d1");
		d2.in();
		float a=10.f;
		int b=5;
		float f=b;
	     int x=(int)a;
	}

}
