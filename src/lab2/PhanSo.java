package lab2;

import java.util.Scanner;

public class PhanSo {
	private int mauso, tuso;
	public PhanSo()
	{
		mauso=1;
		tuso=1;
	}
	public PhanSo(int x, int y) {
	tuso=x;
	mauso=y;
	}
	public void nhap()
	{
		Scanner sc= new Scanner(System.in);
			System.out.println("Nhap tu so:"); tuso=sc.nextInt();
			System.out.println("Nhap mau so:"); mauso=sc.nextInt();
		while(mauso==0)
		{
			System.out.println("Nhap lai mau so:");
			mauso=sc.nextInt();
		}
	}
	public void hienthi()
	{
		if(tuso==0) System.out.println("0");
		else if(mauso==1) System.out.println(tuso);
		else System.out.println(tuso + "/" + mauso);
	}
	public void nghichDao()
	{
		int t=tuso;
		tuso=mauso;
		mauso=t;
	}
	public PhanSo giaTriNghichDao()
	{
		PhanSo d= new PhanSo(mauso, tuso);
		return d;
	}
	public float giaTri()
	{
		return (float)( tuso/mauso);
	}
	public boolean lonHon(PhanSo a)
	{
		return (giaTri() > a.giaTri());
	}
	public PhanSo nhan(PhanSo a)
	{
		PhanSo c= new PhanSo();
		c.mauso= mauso*a.mauso;
		c.tuso= tuso*a.tuso;
		return c;
	}
	public PhanSo cong(PhanSo a)
	{
		PhanSo c = new PhanSo();
		if(mauso != a.mauso)
		{
			c.tuso=(tuso*a.mauso) + (a.tuso*mauso);
			c.mauso=(mauso * a.mauso);
		}
		else 
		{
			c.tuso= tuso + a.tuso;
			c.mauso=mauso;
		}
		return c;
	}
	public PhanSo tru(PhanSo a)
	{
		PhanSo c = new PhanSo();
		if(mauso != a.mauso)
		{
			c.tuso=(tuso*a.mauso)  -(a.tuso*mauso);
			c.mauso=(mauso * a.mauso);
		}
		else 
		{
			c.tuso= tuso - a.tuso;
			c.mauso=mauso;
		}
		return c;
	}
	public PhanSo chia(PhanSo a)
	{
		return new PhanSo(tuso*a.mauso, mauso*a.tuso);
	}
	public PhanSo cong(int n)
	{
		return new PhanSo(tuso + n*mauso, mauso);
	}
	public PhanSo tru(int n)
	{
		return new PhanSo(tuso - n*mauso, mauso);
	}
	public PhanSo nhan(int n)
	{
		return new PhanSo(tuso*n, mauso);
	}
	public PhanSo chia(int n)
	{
		return new PhanSo(tuso, mauso*n);
	}
	
}
