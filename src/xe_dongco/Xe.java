//MSSV: B2203510    Tran Van Luong
//May 27, stt27, p204, de 02
package xe_dongco;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Xe {
	private String so, ten;
	private long gia;
	private char tthai;
	private DCo dc;
	public Xe()
	{
		so = new String();
		ten = new String();
		gia=0L;
		tthai='K';
		dc= new DCo();
	}
	public Xe(Xe x)
	{
		so = new String(x.so);
		ten= new String(x.ten);
		gia=x.gia;
		tthai=x.tthai;
		dc= new DCo(x.dc);
	}
	public void nhap()
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("Nhap Bien so xe:");
		so=sc.nextLine();
		System.out.println("Nhap ten chu xe:");
		ten=sc.nextLine();
		System.out.println("Nhap gia tien: ");
		gia=sc.nextLong();
		sc.nextLine();
		System.out.println("Nhap trang thai luu hanh cua xe(C/K): ");
		tthai=sc.nextLine().charAt(0);
		System.out.println("Nhap thong thong tin dong co:");
		dc.nhap();
	}
	public void in()
	{
		System.out.println("Bien so xe: " + so);
		System.out.println("Ten chu xe: "+ ten);
		System.out.println("Gia tien: " + gia);
		System.out.println("Trang thai luu hanh: " + tthai);
		dc.in();
	}
	public String layloai()
	{
		return dc.getloai();
	}
	public char gettthai()
	{
		return tthai;
	}
	public String getso()
	{
		return so;
	}
	public String getngay()
	{
		return dc.getngay();
	}
	public float getgia()
	{
		return gia;
	}
	public float getlephi()
	{
		return (float) gia*(0.1f);
	}
	public static void main(String args[])
	{
		Set<String> dsdc = new HashSet<String>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap so xe: ");
		int m= sc.nextInt();
		Xe ds1[];
		ds1= new Xe[m];
		for(int i=0; i<m; i++)
		{
			ds1[i]= new Xe();
			System.out.println("Nhap thong tin cua xe thu " + (i+1));
			ds1[i].nhap();
			dsdc.add(ds1[i].layloai());
		}
		for(int i=0; i<m; i++)
		{
			System.out.println("Thong tin cua xe thu " + (i+1));
			ds1[i].in();
			System.out.println("Le phi truoc ba: " + ds1[i].getlephi());
		}
		//in Danh sach xe khong luu hanh hoac gia tri < 10000000
		System.out.println("-----------------------------------------");
		System.out.println("Danh sach xe khong luu hanh hoac gia tri < 10000000");
		for(int i=0; i<m; i++)
		{
			if(ds1[i].getgia() <10000000  || ds1[i].gettthai()=='K')
			{
				System.out.println(ds1[i].getso());
			}
		}
		for(String element : dsdc)
		{
			float t=0.0f;
			for(int i=0; i<m; i++)
			{
				if(ds1[i].layloai().equals(element))
				{
					int thang=ds1[i].dc.getthang();
					int nam=ds1[i].dc.getnam();
					if((nam ==2000 && thang <10) || nam <2000)
					{
						t=t+ ds1[i].getlephi();
					}
				}
			}
			if(t!=0)
			System.out.println("Tong phi truoc ba cua xe cos dong co " + element + ": " + t);
		}
		
		
	}
	
}

