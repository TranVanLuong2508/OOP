package lab4;

import java.util.Scanner;

import lab3.SinhVien;

public class SinhVienCNTT extends SinhVien {
	private String taikhoan, matkhau,email;
	public SinhVienCNTT()
	{
		super();
		taikhoan=new String();
		matkhau=new String();
		email = new String();
	}
	public SinhVienCNTT(SinhVienCNTT s)
	{
		super((SinhVien) s);
		taikhoan=new String();
		matkhau=new String();
		email = new String();
	}
	public void nhap()
	{
		super.nhap();
		super.nhapdiem();
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap taikhoan:");
		taikhoan=sc.nextLine();
		System.out.println("Nhap matkhau:");
		matkhau=sc.nextLine();
		System.out.println("Nhap email:");
		email=sc.nextLine();
	}
	public void in()
	{
		super.in();
		System.out.println(taikhoan + ", " + email);
	}
	public String toString()
	{
		return super.toString() + (taikhoan + ", " + email);
	}
	public String getEmail() {
		return email;
	}
	public void doimatkhau(String newpass)
	{
		matkhau=new String(newpass);
	}
}
