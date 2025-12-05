//MSSV B2203510, Tran Van Luong , lop hoc phan3
//May so 27, de 03
package chibo_dangvien;

import java.util.Scanner;

public class ChiBo {
	private String macb , tencb;
	private int slg;
	//ham xay dung ba doi so
	public ChiBo(String macb1, String tencb1, int slg1)
	{
		macb= new String(macb);
		tencb= new String(tencb);
		slg=slg1;
	}
	public ChiBo()
	{
		macb= new String();
		tencb= new String();
		slg=0;
	}
	//ham xay dung sao chep
	public ChiBo(ChiBo c)
	{
		macb= new String(c.macb);
		tencb= new String(c.tencb);
		slg=c.slg;
	}
	//nhap
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap ma Chi bo:");
		macb=sc.nextLine();
		System.out.println("Nhap ten chi bo:");
		tencb=sc.nextLine();
		System.out.println("Nhap so dang vien:");
		slg=sc.nextInt();
	}
	//in
	public void in()
	{
		System.out.println("Ma Chi bo: " + macb);
		System.out.println("Ten chi bi: " + tencb);
		System.out.println("So dang vien: " + slg);
	}
	public int getsluong()
	{
		return slg;
	}
	public String getchibo()
	{
		return tencb.trim();
	}
	public String getmacb()
	{
		return macb.trim();
	}
	public static void main(String args[])
	{
		ChiBo cb1 = new ChiBo();
		System.out.println("Nhap thong tin cho cb1: ");
		cb1.nhap();
		System.out.println("Thong tin cua cb1 da nhap:");
		cb1.in();
		//tao chi bo cb2 sao chep tu chi bo cb1
		ChiBo cb2 = new ChiBo(cb1);
		System.out.println("Thong tin chi bo cb2 sao chep tu cb1: ");
		cb2.in();
	}
}
