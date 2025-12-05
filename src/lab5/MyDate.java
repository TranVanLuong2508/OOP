package lab5;

import java.util.Scanner;

public class MyDate {
	private int d,m,y;
	public MyDate()
	{
		d=m=1;
		y=2024;
	}
	public MyDate(MyDate day)
	{
		d=day.d;
		m=day.m;
		y=day.y;
	}
	public void in()
	{
		System.out.println(d+"/" + m + "/" + y);
	}
	public String toString()
	{
		return (d+"/" + m + "/" + y);
	}
	public MyDate(int d1, int m1, int y1)
	{
		d=d1;
		y=y1;
		m=m1;
	}
	public boolean hle()
	{
		if(m > 12) return false;
		int max[]= {0,31,28,31,30,31,30,31,31,30,31,30,31};
		if(y%400==0 || (y%4==0 && y%100!=0))
		{
			max[2]=29;
		}
		return (d<=max[m]);
	}
	public MyDate ngayHomSau() {
		MyDate kq = new MyDate(d, m, y);
		kq.d += 1;
		if(!kq.hle()) {
			kq.d = 1;
			kq.m = (kq.m == 12) ? 1 : kq.m + 1;
			kq.y = (kq.m == 1) ? kq.y + 1 : kq.y;
		}
		return kq;
    }
    
    public MyDate congNgay(int n) {
		MyDate kq = new MyDate(d, m, y);
		for(int i = 1; i <= n; i++) {
			kq.d += 1;
			if(!kq.hle()) {
				kq.d = 1;
				kq.m = (kq.m == 12) ? 1 : kq.m + 1;
				kq.y = (kq.m == 1) ? kq.y + 1 : kq.y;
			}
		}	
		return kq;
    }
    public void nhap() {
		Scanner sc = new Scanner(System.in);	
		do {
			System.out.print("Nhap ngay: ");
			d = sc.nextInt();
			System.out.print("Nhap thang: ");
			m = sc.nextInt();
			System.out.print("Nhap nam: ");
			y = sc.nextInt();
			if (!hle())
				System.out.println("\nNhap ngay sai !!!! Nhap lai: ");
		} while (!hle());
    }
}
