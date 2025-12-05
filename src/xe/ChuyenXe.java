package xe;

import java.util.ArrayList;
import java.util.Scanner;
public class ChuyenXe  {
	private String  tenlx, nden;
	private int mso;
	private float dthu ;
	private Xe x;
	public ChuyenXe()
	{
		x= new Xe();
		tenlx= new String();
		nden= new String();
		mso=0;
		dthu=0.0f;
	}
	public ChuyenXe(ChuyenXe c)
	{
		x= new Xe(c.x);
		tenlx = new String(c.tenlx);
		nden= new String(c.nden);
		mso=c.mso;
		dthu=c.dthu;
	}
	public void nhap()
	{
		x.nhap();
		Scanner sc= new Scanner(System.in);
		System.out.println("Nhap ma so chuyen xe:" );
		mso=sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap ten lai xe:");
		tenlx= sc.nextLine();
		System.out.println("Nhap noi den:");
		nden= sc.nextLine();
		System.out.println("Nhap doanh thu:");
		dthu=sc.nextFloat();
	}
	public void  in()
	{
		x.in();
		System.out.println("Nhap ma so chuyen xe: " + mso );
		System.out.println("Nhap ten lai xe: " + tenlx);
		System.out.println("Nhap noi den:" + nden);
		System.out.println("Nhap doanh thu:" + dthu);
	}
	public String toString()
	{
		return "hello";
	}
	public char gettthai()
	{
		return x.gettthai();
	}
	public float getdthu()
	{
		return dthu;
	}
	public int getmaso()
	{
		return mso;
	}
	public String getloai()
	{
		return x.getloai();
	}
	public String getThangNam()
	{
		return x.getThangNam();
	}
	public float getloinhuan()
	{
		return (float) (dthu*0.3f);
	}
	public static void main (String args[])
	{
//		ArrayList<String> dsloai= new ArrayList<>();
//		ArrayList<String> dsngay = new ArrayList<>();
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Nhap so luong chuyen xe :");
//		int m= sc.nextInt();
//		ChuyenXe ds[];
//		ds= new ChuyenXe[m];
//		for(int i=0; i<m; i++)
//		{
//			System.out.println("Nhap thong tin cua chuyen xe thu " + (i+1) + ":");
//			ds[i]= new ChuyenXe();
//			ds[i].nhap();
//			if(!dsloai.contains(ds[i].getloai())) dsloai.add(ds[i].getloai());
//			if(!dsngay.contains(ds[i].getThangNam())) dsngay.add(ds[i].getThangNam());
//		}
//		System.out.println("Danh sach ma so cua cac chuyen xe bi huy hoac doanh thu < 100000:");
//		int count=0;
//		for(int i=0; i<m ;i++)
//		{
//			if(ds[i].x.gettthai()=='K' || ds[i].getdthu() <100000)
//			{
//				System.out.println("\n"+ds[i].getmaso());
//				count++;
//			}
//		}
//		if(count==0) System.out.println("Khong ton tai cac chuyen xe bi huy hoac doanh thu < 100000");
////		System.out.println("so loai xe:" + dsloai.size());
////		System.out.println("So ngaythang: " + dsngay.size());
//		for(int i=0; i<dsngay.size(); i++)
//		{
//			System.out.println("Tong loi nhuan cua " + dsngay.get(i) + ":");
//			for(int j=0; j <dsloai.size(); j++)
//			{
//				float tongloinhuan=0.0f;
//				for(int k= 0; k<m; k++)
//				{
//					if(ds[k].getloai().equals(dsloai.get(j)) == true && 
//							ds[k].getThangNam().equals(dsngay.get(i)) == true)
//					{
//						tongloinhuan+=ds[k].getloinhuan();
//					}
//				}
//				System.out.println( "cua loai " + dsloai.get(j)+ ": " + String.format("%.2f", tongloinhuan));
//			}
//		}
		ChuyenXe x1= new ChuyenXe();
		System.out.println(x1);
	}
	

}
