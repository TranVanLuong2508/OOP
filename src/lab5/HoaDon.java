package lab5;

import java.util.Scanner;

public class HoaDon {
	private String mso, tde,nvien;
	private ChiTiet ds[];
	private MyDate d;
	private KhachHang	khach;
	public HoaDon()
	{
		mso= new String();
	    tde= new String();
		nvien= new String();
		d= new MyDate();
		ds=  new ChiTiet[20];
		khach= new KhachHang();
	}
	public HoaDon(HoaDon hd )
	{
		mso = new String(hd.mso);
		tde= new String(hd.tde);
		nvien= new String(hd.nvien);
		d = new MyDate(hd.d); // goi ham xay dung MyDate
		khach= new KhachHang(hd.khach);
		 ds= new ChiTiet[20];
		 for(int i=0; i< hd.ds.length; i++)
		 {
			 if(ds[i]==null) break;
			 else ds[i]= new ChiTiet(hd.ds[i]);
		 }
	}
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("\nNhap ma so hoa don:");
		mso=sc.nextLine();
		System.out.println("\nNhap tieu de hoa don: ");
		tde=sc.nextLine();
		System.out.println("\nNhap ten nhan vien: ");
		nvien=sc.nextLine();
		System.out.println("\nNhap thoi gian lap don:");
		d.nhap();
		System.out.println("\nNhap thong tin khach hang(1) hay khach hang VIP(2):");
		int choose= sc.nextInt();
		if(choose==1) khach=new KhachHang();
		else if (choose==2) khach = new KhachHangVip();
		khach.nhap();
		System.out.println("\nNhap so luong mua hang: ");
		int sl= sc.nextInt();
		for(int i=0; i<sl; i++)
		{
		    System.out.println("\nNhap thong tin cua hang hoa thu " + (i+1) );
		    ds[i]= new ChiTiet();
		    ds[i].nhap();
		}
	}
	public void in()
	{
		
		System.out.println("--------------------------------------");
  		System.out.println("\nThong tin cua hoa don nhu sau: ");
		System.out.println("\nMa so hoa don: " + mso);
		System.out.println("\nTieu de cua hoa don: " + tde);
		System.out.println("\nNhan vien in hoa don: " + nvien);
		System.out.println("\nNgay xuat hoa don: " + d);
		System.out.println("\nThong tin cua cac san pham: ");
		for(int i=0; i<ds.length; i++){
			if (ds[i]==null) break;
			else System.out.println("," + ds[i]);
		}
		
	    System.out.println(", tong tien: "+ tongtien());
	}
	public float tongtien()
	{
		int t=0;
		for(int i=0; i<ds.length; i++)
		{
			if(ds[i]==null) break;
			else t=t + ds[i].ttien();
		}
		
		return (float) t*(1-khach.lay_tLeGiam());
	}
}
