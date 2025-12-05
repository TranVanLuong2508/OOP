package lab4;

import lab2.Diem;

public class SDDiemM {
	public static void main(String args[])
	{
		Diem a = new Diem(4,5);
		System.out.println("toa do x cua a:" + a.giaTriX());
		DiemM A= new DiemM(5,10, "trang");
		System.out.println("Toa do diem A:");
		A.hienThi();
		A.doiDiem(10, 8);
		System.out.println("Toa do cua A sau khi doi:" );
		A.hienThi();
		A.ganM("Vang");
		A.hienThi();
	}
}
