package xe;

import java.util.Scanner;

public class Xe {
	private String soxe, ngay, loai;
	private char tthai;
	public Xe()
	{
		soxe=new String();
		ngay=new String();
		loai=new String();
		tthai='K';
	}
	public Xe( Xe x)
	{
		soxe= new String(x.soxe);
		ngay=new String(x.ngay);
		loai=new String(x.loai);
		tthai=x.tthai;
	}
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap so xe: ");
		soxe=sc.nextLine();
		System.out.println("Nhap ngay dang kiem (DD/MM/YYYY):");
		ngay=sc.nextLine();
		System.out.println("Nhap loai xe: ");
		loai=sc.nextLine();
		System.out.println("Cho phep luu hanh hay khong? (C/K)");
		tthai=sc.nextLine().charAt(0);
	}
	public void in()
	{
		System.out.println("So xe: " + soxe);
		System.out.println("Ngay dang kiem: "+ ngay);
		System.out.println("Loai xe: "+ loai);
		if(tthai=='C') System.out.println("Trang thai luu hanh : Cho phep");
		else if(tthai=='K') System.out.println("Trang thai luu hanh: Khong cho phep");
	}
	public static void main(String args[]) {
		Xe x1 = new Xe();
		System.out.println("Nhap thong tin cho xe x1: ");
		x1.nhap();
		System.out.println("Thong tin cua xe x1 la: ");
		x1.in();
		Xe x2= new Xe(x1); // sao chep x2 tu x1
		System.out.println("Thong tin cua x2 sao chep tu x1 la :");
		x2.in();
	}
	public char gettthai()
	{
		return tthai;
	}
	public String getloai()
	{
		return loai;
	}
	public String getThangNam()
	{
		return ngay.substring(ngay.indexOf('/')+1);
	}
	
}
