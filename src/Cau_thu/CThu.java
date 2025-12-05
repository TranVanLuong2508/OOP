package Cau_thu;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CThu extends CNguoi {

	 int so;
	private String vtri;
	private long bthang;
	private String mua, clbo;
	public CThu()
	{
		super();
		so=0;
		vtri=new String();
		bthang=0L;
		mua = new String();
		clbo=new String();
	}
	public CThu(CThu c)
	{
		super((CThu) c);
		so=c.so;
		vtri=new String(c.vtri);
		bthang=c.bthang;
		mua= new String(c.mua);
		clbo=new String(c.clbo);
	}
	public void in()
	{
		super.in();
		System.out.println("So ao thi dau: " + so);
		System.out.println("Vi tri thi dau: " + vtri);
		System.out.println("So ban thang: " + bthang);
		System.out.println("Mua giai thi dau: "+ mua);
		System.out.println("Cau lac bo thi dau: " + clbo);
	}
	public void nhap()
	{
		super.nhap();
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap so ao thi dau: ");
		so= sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap vi tri thi dau:");
		vtri=sc.nextLine();
		System.out.println("Nhap so ban thang: ");
		bthang=sc.nextLong();
		sc.nextLine();
		System.out.println("Nhap mua giai:");
		mua=sc.nextLine();
		System.out.println("Nhap cau lac bo thi dau: ");
		clbo=sc.nextLine();
	}
	public float tinhLuong()
	{
		long luongcoban= 7000000;
		long luongtangthem=0;
		if(vtri.equals("thu mon")) luongtangthem =3000000;
		else if (vtri.equals("hau ve")) luongtangthem=4000000;
		else if (vtri.equals("trung ve")) luongtangthem= 4500000;
		else if(vtri.equals("tien ve")) luongtangthem=5000000;
		else if (vtri.equals("tien dao")) luongtangthem= 7000000;
		long luongthuong= 500000*bthang;
		long luongkthue=luongcoban + luongtangthem + luongthuong;
	    float luongkq=luongkthue - ((luongkthue*10)/100);
		return luongkq;
	}
	 public long getbthang()
	 {
		 return bthang;
	 }
	 public String getmua()
	 {
		 return mua.trim();
	 }
	 public String getclbo()
	 {
		 return clbo.trim();
	 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap so nguoi trong danh sach:");
		int n= sc.nextInt();
		CNguoi ds[];
		ds= new CNguoi[n];
		//Nhap danh sach
//		ArrayList<String> dsmua = new ArrayList<>();
//		ArrayList<String> dsclbo= new ArrayList<>();
		Set<String> dsmua = new HashSet<>();
		Set<String> dsclbo = new HashSet<>();
		char c;
		for(int i=0;i<n ; i++)
		{
			System.out.println("Nhap nguoi thu " + (i+1) + ":");
			System.out.println("Nhap 1 ->Con nguoi");
			System.out.println("Nhap 2 -> Cau thu");
			c=sc.next().charAt(0);
			if(c=='1') ds[i]=new CNguoi();
			else if(c=='2') ds[i] = new CThu();
			ds[i].nhap();
			if( ds[i].getmua()!="") dsmua.add(ds[i].getmua());
			if( ds[i].getclbo()!="" ) dsclbo.add(ds[i].getclbo());
		}
		System.out.println("---------------------------------------------------");
		for(int i=0;i<n;i++){
			System.out.println("\nThong tin doi tuong thu "+(i+1));
			ds[i].in();
		}
		for(int i=0; i<n; i++)
		{
			if(ds[i].tinhLuong()!=-1)
			{
				System.out.println("Tien luong cua cau thu " + ds[i].getName()+ ": " + ds[i].tinhLuong());
			}
		}
		for(String elementclb : dsclbo)
		{
			System.out.println("So ban thang ghi duoc moi mua gia cua clb: " + elementclb);
			for( String elementmua: dsmua)
			{
				System.out.println("Mua giai:" + elementmua);
				int t_28=0, t_1824=0, t_2528=0;
				for(int k=0; k<n; k++)
				{
					if(ds[k].tinhLuong()!=-1)
					{
						if(ds[k].getmua().equals(elementmua) && ds[k].getclbo().equals(elementclb))
						{
							if(ds[k].gettuoi() > 28) t_28+=ds[k].getbthang();
							else if(ds[k].gettuoi()>=25 && ds[k].gettuoi()<=28) t_2528+=ds[k].getbthang();
							else if(ds[k].gettuoi()>=18 && ds[k].gettuoi()<=24) t_1824+=ds[k].getbthang();
						}
				}
				}
				System.out.println("Ban thang cua cac cau thu tuoi > 28: " + t_28);
				System.out.println("ban thang cua cac cau thu tuoi 18-24: " + t_1824);
				System.out.println("Ban thang cua cac cau thu tuoi 25-28: "+ t_2528);
			}
		}
		CThu c1 =new CThu();
		CNguoi c2= new CNguoi();
	}

}
