package lab2;

import java.util.Scanner;

public class SDPhanSo {
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		PhanSo a= new PhanSo(3,7);
		PhanSo b= new PhanSo(4,9);
		//hien thi hai phan so ra man hinh
		System.out.println("Phan so a la:"); a.hienthi();
		System.out.println("Phan so b la:"); b.hienthi();
		PhanSo x = new PhanSo();
		PhanSo y= new PhanSo();
		x.nhap();
		y.nhap();
		System.out.println("Phan so nghich dao cua x:");
		x.giaTriNghichDao().hienthi();
		System.out.println("Tong x + y:");
		x.cong(y).hienthi();
		System.out.println("phan so x + 10:");
		x.cong(10).hienthi();
		System.out.println("Nhap n:");
		int n= sc.nextInt();
		PhanSo ds[]= new PhanSo[n];
		for(int i=0; i<n; i++)
		{
			ds[i]=new PhanSo();
			ds[i].nhap();
		}
		PhanSo sum= new PhanSo();
		sum=ds[0];
		for(int i=1; i<n; i++)
		{
			sum = sum.cong(ds[i]);
			
		}
		System.out.println("tong cua n phan so tren la:");
		sum.hienthi();
		PhanSo max =new PhanSo();
		max=ds[0];
		for(int i=1; i<n; i++)
		{
		   if(ds[i].lonHon(max)) max=ds[i];
		}
		System.out.println("Phan so lon nhat la:"); 
		max.hienthi();
		for(int i=0; i<n; i++)
		{
			for(int j=i+1; j<n;j++)
			{
				if(ds[i].lonHon(ds[j])) {
					PhanSo t= new PhanSo();
					t=ds[i];
					ds[i]=ds[j];
					ds[j]=t;
				}
			}
		}
		System.out.println("sap xep day tu nho den lon:");
		for(int i=0; i<n ;i++)
		{
			ds[i].hienthi();
		}
		
	}
}
