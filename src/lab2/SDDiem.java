package lab2;

public class SDDiem {
	public static  void main(String[] args)
	{
	 //tao diem a co toa do la (3,4), hien thi diem a ra man hinh
		Diem A= new Diem(3,4); 
		System.out.print("Diem A la:");
		A.hienThi();
	//tao diem B voi gia tri nhap vao ban phim, hien thi B ra man hinh 
		Diem B=new Diem(); B.nhapDiem();
		System.out.print("Diem B la:");
		B.hienThi();
	//tao diem C doi xung B qua goc toa do, hien thi C ra man hinh
		Diem C= new Diem(-B.giaTriX(), -B.giaTriY());
		System.out.println("Diem C la:");
		C.hienThi();
		System.out.println("Khoang cach tu B den tam O: " + B.khoangCach());
		System.out.println("Khoang cach tu A den B: " + A.khoangCach(B));
		
	}
}
