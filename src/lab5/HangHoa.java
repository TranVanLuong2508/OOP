package lab5;

import java.util.Scanner;

public class HangHoa {
	private String mhh,tenhh,nsx;
	public HangHoa()
	{
		mhh= new String();
		tenhh=new String();
		nsx=new String();
	}
	public HangHoa(HangHoa h)
	{
		mhh = new String(h.mhh);
		tenhh = new String(h.tenhh);
		nsx = new String(h.nsx);
	}
	public HangHoa(String mhh1, String hten1, String nsx1){
		mhh = new String(mhh1);
		tenhh = new String(hten1);
		nsx = new String(nsx1);
	}
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("\nNhap ma hang hoa: ");
		mhh= sc.nextLine();
		System.out.println("\nNhap ten hang hoa: ");
		tenhh=sc.nextLine();
		System.out.println("\nNhap nsx:");
	}
	public void in(){
		System.out.print("[" + mhh + " - " + tenhh + " - " + nsx + "]");
	}
	public String toString()
	{
		return ("[" + mhh + " - " + tenhh + " - " + nsx + "]");
	}
}
