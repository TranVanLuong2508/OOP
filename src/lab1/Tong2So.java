package lab1;
import java.util.Scanner;
public class Tong2So {
	public int nhap(){
		Scanner sc = new Scanner(System.in);
		int n=0; 
		String S=" ";
		do {
			System.out.println("Nhap vao 1 so:");
			S=sc.nextLine();
			try {
				n=Integer.parseInt(S);
			}
			catch(Exception ex){
				System.out.println("Ban nhap sai dinh dang so!Nhap lai");
				n= Integer.MAX_VALUE;
			}
		}
		while(n==Integer.MAX_VALUE);
		return n;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tong2So t= new Tong2So();
		System.out.println("Nhap a");
		int a =t.nhap();
		System.out.println("Nhap b");
		int b=t.nhap();
		System.out.println("Tong" + a +"+" +b + "="+(a+b) );
	}

}
