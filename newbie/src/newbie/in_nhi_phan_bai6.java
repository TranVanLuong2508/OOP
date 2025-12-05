package newbie;

import java.util.Scanner;

public class in_nhi_phan_bai6 {

	public static int nguyen_to(int x) {
		if(x <= 1) return 0;
		
		for(int i=2; i<= Math.sqrt(x); i++)
		{
			if(x%i == 0) return 0;
		}
		return 1;
	}
	
	
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		int nt = nguyen_to(x);
		if(nt==0)
		{
			System.out.println(x + " không phải là số nguyên tố!");
		}else {
			String chuyensang_nt = Integer.toBinaryString(x);
			System.out.println(chuyensang_nt);
		}
	}

}
