package lab5;

import java.util.Scanner;

public class KhachHang {
	private String cccd,hten;
	private int nsinh;
	public KhachHang()
	{
		cccd= new String();
		hten= new String();
		nsinh =1;
	}
	public KhachHang(KhachHang kh)
	{
		cccd= new String(kh.cccd);
		hten= new String(kh.hten);
		nsinh=kh.nsinh;
	}
	public void nhap()
	{
		System.out.println("\nNhap thong tin khach hang:");
		Scanner sc = new Scanner(System.in);
		System.out.println("\nNhap cccd:");
		cccd=sc.nextLine();
		System.out.println("\nNhap ho ten:");
		hten = sc.nextLine();
		System.out.println("\nNhap nam sinh");
		nsinh=sc.nextInt();
	}
	public void in()
	{
		System.out.println("\nThong tin khach hang: ");
		System.out.println("\nCCCD:" + cccd);
		System.out.println("\nHo ten:" + hten);
		System.out.println("\nNhap nam sinh" + nsinh);
	}
	public float lay_tLeGiam(){
		return 0;
	}
}
