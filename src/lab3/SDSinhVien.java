package lab3;

import java.util.Scanner;

public class SDSinhVien {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		SinhVien s = new SinhVien();
//		System.out.println("Nhap thong tin cho sv:");
//		s.nhap();
//		s.nhapdiem();
//		System.out.println("dki them mon LTHDT cho sv:");
//		s.dkhp("LTHDT");
//		System.out.println("Hien thi thong tin sv");
//		System.out.println(s.toString());
		SinhVien ds[];
		System.out.println("Nhap so sv: ");
		int n=sc.nextInt();
		sc.nextLine();
		ds= new SinhVien[n];
		for(int i=0; i<n; i++)
		{
			ds[i]=new SinhVien();
			System.out.println("Nhap thong tin cho sv thu "+(i+1)+":");
			ds[i].nhap();
			ds[i].nhapdiem();
			
		}
	    System.out.println("Danh sach sinh vien bi canh bao hoc vu: ");
	    for(int i=0;i<n ; i++){
	    	if(ds[i].dtb()<1) System.out.println(ds[i].toString());
	    }
	    float max=0;
	    int index = 0;
	    for(int i=0; i<n; i++){
	    	if(ds[i].dtb()>max) {
	    		max=ds[i].dtb();
	    		index=i;
	    	}
	    }
	    System.out.println("Sinh vien co diem tb cao nhat: ");
	    System.out.println(ds[index].hoten() +": " + ds[index].dtb());
	   System.out.println("Danh sach sv sau khi sap xep");
	    for(int i=0; i<n; i++)
	   {
		   for(int j=i+1; j<n; j++)
		   {
			   if(ds[i].layten().compareTo(ds[j].layten())>0)
			   {
				  SinhVien t = ds[i];
				  ds[i]=ds[j];
				  ds[j]=t;
			   }
			   
		   }
	   }
	    for(int i=0; i<n; i++){
	    	System.out.println(ds[i].toString());
	    }

}}