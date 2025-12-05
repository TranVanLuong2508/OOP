package lab2;

public class SDDate {
	public static void main(String[]  args)
	{
		Date c= new Date(25,1,2024);
		System.out.println("Ngay c la:"); c.hienthi();
		System.out.println("Ngau hsau cua ngay c la:");
		c=c.cong();
		c.hienthi();
		System.out.println("Ngay sau 36000 ngay:");
		c=c.cong(36000);
		c.hienthi();
		
	}
}
