package thi_thu_1;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class GDichTTe extends GDich {
	private Float dgia;
	private int sluong;
	private char loai;
	private float tgia;
	public GDichTTe()
	{
	
		super();
//		mgd=0;
		dgia=0.0f;
		sluong=0;
		loai='\0';
		tgia=0.0f;
	}
	public void nhap()
	{
		super.nhap();
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap don gia tien:");
		dgia=sc.nextFloat();
		System.out.println("Nhap so luong san pham:");
		sluong=sc.nextInt();
		System.out.println("Nhap loai tin te (USD, EURO, VND:");
		loai=sc.next().charAt(0);
		System.out.println("Nhap ti gia: ");
		tgia=sc.nextFloat();
	}
	//ham in
	public void in()
	{
		super.in();
		System.out.println("Don gia tien: " + dgia);
		System.out.println("So luong san pham: " +sluong);
		System.out.println("Loai tien te: " + loai);
		System.out.println("Ti gia tien: " + tgia);
	}
	//ham tinh tien
	public float thanhTien()
	{
		float tien=dgia*sluong*tgia;
		return tien;
	}
	public int getsoluong()
	{
		return sluong;
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		Set<String> thangnam= new HashSet<String>();
		System.out.println("Nhap so doi tuong n trong danh sach:");
		int n=sc.nextInt();
		GDich ds[];
		ds= new GDich[n];
		sc.nextLine();
		int c;
		for(int i=0; i<n; i++)
		{
			System.out.println("Ban muon Giao dich hay Giao dich tien te thu: " + (i+1) + "\n1.Giao dich:\n2.Giao dich tien te:");
			c=sc.nextInt();
			if(c==1) ds[i]= new GDich();
			else if (c==2) ds[i]=new GDichTTe();
			ds[i].nhap();
			if(ds[i].getsoluong() >0) thangnam.add(ds[i].getThangNam());
		}
		for(int i=0;i<n;i++) {
			System.out.println("Thong tin doi tuong thu: "+(i+1));
			ds[i].in();
		} 
		for(int i=0; i<n; i++)
		{
			if(ds[i].gettthai()==true && ds[i].thanhTien()>200000)
			System.out.println("Ma giao dich cua giao dich >2000000: " + ds[i].getmgd() + "  ");
		}
		for(String element:thangnam)
		{
			System.out.println("So tien cua cac giao dich tie te (trang thai la true) trong " + element + ": " );
			for(int i=0; i<n; i++)
			{
				if(ds[i].getsoluong() > 0 && ds[i].getThangNam().equals(element) && ds[i].gettthai())
				{
					System.out.println("Ma gia dich: "+ ds[i].getmgd() +" Co so tien la:" + String.format("%.2f", ds[i].thanhTien()));
				}
			}
		}
//		GDichTTe gd= new GDichTTe();
//		GDich gd1= new GDich();
	}
}
