package lab2;

import java.util.Scanner;

public class Date {
	private int d, m, y;
	public Date()
	{
		d = 1;
		m = 1;
		y = 2024;
	}
	
	public Date(int d1, int m1, int y1)
	{
		d = d1; m = m1; y = y1;
	}
	public Date(Date a){
		d=a.d;
		m=a.y;
		m =a.m;
	}
	public void hienthi()
	{
		System.out.println(d + "/" + m + "/" + y);
	}
	public String toString()
	{
		return (d + "/" + m + "/" + y);
	}
	public boolean Hle()
	{
		boolean h = false;
		int max[] = {0,31,28,31,30,31,30,31,31,30,31,30,31};
		if(y%4 == 0) max[2] = 29;
		
		if(d>0 && m>0 && y>0 && m<13 && d<=max[m]) h = true;
		
		return h;
	}
	
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		do {
			System.out.print("Nhap ngay: "); d = sc.nextInt();
			System.out.print("Nhap thang: "); m = sc.nextInt();
			System.out.print("Nhap nam: "); y = sc.nextInt();
			
			if(!Hle()) System.out.println("Ngày không hợp lệ, nhập lại!");
		}while(!Hle());
	}
	
	public Date cong() {
		Date c = new Date(d,m,y);
		c.d++;
		if(!c.Hle())
		{
			c.d = 1;
			c.m ++;
			if(!c.Hle())
			{
				c.m = 1;
				c.y++;
			}
		}
		return c;
	}
	public Date cong(int n) {
		Date c = new Date(d,m,y);
		for(int i=0; i<n; i++)
		{
			c = c.cong();
		}
		return c;
	}
}