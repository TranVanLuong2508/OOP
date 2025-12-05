package lab3;

import lab2.Diem;

public class SDDoanThang {
	public static void main(String[] args) {
		Diem a=new Diem(2,5);
		Diem b=new Diem(20,35);
		DoanThang AB= new DoanThang(a,b);
		AB.tinhtien(5,3);
		DoanThang CD= new DoanThang();
		System.out.println("Nhap CD:");
		CD.nhap();
		System.out.println("Do dai cua CD: " + CD.dodai());
	}

}
