//MSSV B2203510, Tran Van Luong , lop hoc phan3
//May so 27, de 03

package chibo_dangvien;

import java.util.Scanner;

public class DangVien {
	private String hoten, sothe, ngaysinh;
	private float heso;
	private ChiBo cb;
	public DangVien()
	{
		hoten= new String();
		ngaysinh= new String();
		sothe= new String();
		heso=0.0f;
		cb= new ChiBo();
	}
	public String gethoten()
	{
		return hoten;
	}
	public float getheso()
	{
		return heso;
	}
	public String getchibo()
	{
		return cb.getchibo();
	}
	public void in()
	{
		System.out.println("So the cua Dang vien: " + sothe);
		System.out.println("Ho ten: " + hoten);
		System.out.println("Ngay sinh: " + ngaysinh);
		System.out.println("He so luong: " + heso);
		System.out.println("Chi bo Dang vien hoat dong: ");
		cb.in();
	}
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap so the: ");
		sothe=sc.nextLine();
		System.out.println("Nhap Ho ten: ");
		hoten=sc.nextLine();
		System.out.println("Nhap ngay sinh (DD/MM/YYYYY): ");
		ngaysinh=sc.nextLine();
		System.out.println("Nhap he so luong: ");
		heso=sc.nextFloat();
		System.out.println("Nhap Chi bo hoat dong: ");
		cb.nhap();
	}
	public int getnamsinh()
	{
		return Integer.parseInt(ngaysinh.substring(ngaysinh.lastIndexOf('/')+1));
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
//		Set<String> dscb = new HashSet<String>();
		System.out.println("Nhap so luong Dang Vien trong danh sach:");
		int n= sc.nextInt();
		DangVien ds[];
		ds= new DangVien[n];
		for(int i=0; i<n; i++)
		{
			ds[i]= new DangVien();
			System.out.println("Nhap thong tin cho Dang Vien thu " + (i+1) + ":");
			ds[i].nhap();
//			dscb.add(ds[i].getchibo());
		}
		System.out.println("Danh sach Dang Vien sinh sau nam 1975: ");
		for(int i=0; i<n; i++)
		{
			if(ds[i].getnamsinh() > 1975)
			{
				System.out.println("Ho ten: " + ds[i].gethoten()+"  sinh nam: "+ ds[i].getnamsinh()+ "\n");
			}
		}
		System.out.println("Danh sach Dang  vien thuoc Chi Bo mmt va he so luong tu 4.32 tro len:");
		int count=1;
		for(int k=0; k<n; k++)
		{
			if(ds[k].getchibo().equals("mmt") && ds[k].getheso()>=4.32f )
			{
				System.out.println("Dang vien thu : "+count++);
				ds[k].in();
			}
			System.out.println("----------------------------------");
		}
		
	}
	

}
