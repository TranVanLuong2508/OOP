package lab1;

import java.util.Arrays;
import java.util.Scanner;
public class DaySo {
	int ds[],n;
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap so phan tu cua danh sach");
		n=sc.nextInt();
		ds=new int[n];
		for(int i=0; i<n; i++)
		{
			System.out.println("Nhap phan tu thu " + i);
			ds[i]=sc.nextInt();
		}
	}
	public void in(){
		for(int e:ds) System.out.print(" "+e);
		System.out.println(" ");
	}
	public int dem(int x)
	{
		int c=0;
		for(int e:ds)
		{
			if(e==x) c++;
		}
		return c;
	}
	public void sapxep(){
		for(int i =0;i<n-1; i++)
		{
			for(int j= i+1; j<n; j++)
			{
				if(ds[i]>ds[j])
				{
					int t= ds[i];
					ds[i]=ds[j];
					ds[j]=t;
				}
			}
		}
			
	}
	public void xoa(int a)
	{
		for(int i=0; i<ds.length; i++)
		{
			if(ds[i]==a )
			{
				for(int j=i; j<ds.length-1; j++)
				{
					ds[j]=ds[j+1];
				}
				i--;
				ds=Arrays.copyOf(ds, ds.length-1);
			}
		}
	}
	public void xoah(int a)
	{
		for(int i=0;i<ds.length; i++)
		{
			if(ds[i]==a)
			{
				for(int j=i; j<ds.length-1; j++)
				{
					ds[j]=ds[j+1];
				}
				i--;
			   ds=Arrays.copyOf(ds, ds.length -1);
			}
		}
	}
	public void them(int n, int pos) // pos la vi tri: bat dau tu 1->....
	{
		ds=Arrays.copyOf(ds,ds.length+1);
		for(int i=ds.length-1; i>=pos-1; i--)
		{
			ds[i]=ds[i-1];
		}
		ds[pos-1]=n;
	}
	public void capnhat(int pos, int a){
		ds[pos-1]=a;
	}
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
//		DaySo d=new DaySo();
//		d.nhap();
//		d.in();
//		System.out.println("Nhap vao mot so a de dem so lan a xuat hien trong day:");
//		int a =sc.nextInt();
//		System.out.println("Dem so phan tu " +a+": "  + d.dem(a));
//		System.out.println("day so sau khi sap xep:");
//		d.sapxep();
//		d.in();
//		System.out.println("Nhap vao mot so de Xoa khoi Ds:");
//		int b=sc.nextInt();
//		d.xoa(b);
//		d.in();
//		System.out.println("Nhap vao (value,index) phan tu can THEM:");
//		int k=sc.nextInt();
//		int pos=sc.nextInt();
//		d.them(k, pos);
//		System.out.println("day so sau khi them:");
//		d.in();
//		System.out.println("Nhap so m thay the boi n:");
//		int m=sc.nextInt()
//		int n=sc.nextInt();
//		d.capnhat(m,n);
//		System.out.println("Day so sau khi cap nhat");
//		d.in();
		String str="Vu1astudayyyy";
		System.out.println(str.contentEquals("v1study"));
		System.out.println(str.equals("v1study"));
		String s=str.substring(1,4);
		System.out.println("kq: " + s);
		System.out.println(str.lastIndexOf(97, str.length()));
		System.out.println(str.concat("hello"));
		System.out.println(str.substring(2,5)); // tu fromidx deen endidx-1
		String c= new String();
		int n;
		System.out.println("Nhap so c:");
		c=sc.nextLine();
		try {
			 n=Integer.parseInt(c);
		}
		catch(Exception ex) 
		{n=0;
		   }
		System.out.println("gia tri cua c:" + n);
	}

}
