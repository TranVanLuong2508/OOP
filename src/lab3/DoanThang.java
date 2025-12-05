package lab3;

import lab2.Diem;

public class DoanThang  { 
	public Diem d1, d2;
	public DoanThang(){
		d1= new Diem();
		d2= new Diem();
	}
	//ham xay dung sao chep 
	public DoanThang(Diem c, Diem d){
		d1= new Diem(c);
		d2= new Diem(d);
	}
	public DoanThang(int ax, int ay, int bx, int by){
		d1= new Diem(ax,ay);
		d2= new Diem(bx,by);
	}
	public void nhap(){
		System.out.println("Nhap toa do cho d1");
		d1.nhapDiem();
		System.out.println("Nhap toa do cho d2");
		d2.nhapDiem();
	}
	public void in(){
		System.out.println("gia tri cua diem dau" + d1);
		System.out.println("gia tri cua diem cuoi" + d2);
	}
	public void tinhtien(int dx, int dy){
		d1.doiDiem(dx, dy);
		d2.doiDiem(dx, dy);
	}
	public float dodai(){
		return d1.khoangCach(d2);
	}
	
}
