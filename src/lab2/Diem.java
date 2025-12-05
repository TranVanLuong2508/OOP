package lab2;

import java.util.Scanner;

public class Diem {
	private int x,y;
	public Diem() {
		this.x=0; 
		this.y=0;
		
	}
	public Diem(int x1, int y1)
	{
		this.x=x1;
		this.y=y1;
	}
	public Diem(Diem a){
		x=a.x;
		y=a.y;
	}
	public void nhapDiem() {
		Scanner sc = new  Scanner(System.in);
		System.out.println("Nhap x =");
		x=sc.nextInt();
		System.out.println("Nhap y=");
		y=sc.nextInt();
	}	
	public void hienThi()
	{
		System.out.println("("+  this.x + "," + this.y + ")");
	}
	public String toString()
	{
	     return ("("+  this.x + "," + this.y + ")");
	}
	public void doiDiem(int dx, int dy)
	{
		this.x += dx;
		this.y += dy;
		
	}
	public int giaTriX()
	{
		return this.x;
	}
	public int giaTriY()
	{
		return this.y;
	}
	public float khoangCach()
	{
		return (float)Math.sqrt(Math.pow(this.x, 2) + Math.pow(this.y, 2));
	}
	public float khoangCach(Diem d)
	{
		return (float)Math.sqrt(Math.pow(this.x-d.x, 2) + Math.pow(this.y-d.y, 2));
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
			

	}

}
