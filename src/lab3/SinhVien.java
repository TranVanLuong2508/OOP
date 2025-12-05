package lab3;

import java.util.Scanner;

import lab2.Date;

public class SinhVien {
	Scanner sc = new Scanner(System.in);
	private String mssv,hten;
	private Date nsinh;
	private  int  n;
	private String []tenhp,diemhp;
	public SinhVien(){
		mssv = new String();
		hten = new String();
		nsinh= new Date();
		n=0;
		tenhp= new String[60];
		diemhp= new String[60];
    }
	public SinhVien (SinhVien S){
		mssv= new String(S.mssv);
		hten=new String(S.hten);
		n=S.n;
		for(int i=0; i<S.n; i++)
		{
			tenhp[i]= new String(S.tenhp[i]);
			diemhp[i]= new String(S.diemhp[i]);
		}
	}
	public void nhap(){
		
		System.out.println("Nhap ho va ten: ");
		hten= sc.nextLine();
		System.out.println("Nhap mssv");
		mssv=sc.nextLine();
		System.out.println("Nhap ngay sinh: ");
		nsinh.nhap();
		System.out.println("Nhap so HP: ");
	}
	public void nhapdiem(){
		System.out.println("Nhap so mon hoc");
	    n=sc.nextInt();
	    sc.nextLine();
	    for(int i=0; i<n ; i++)
	    {
	    	System.out.println("nhap ten hoc phan thu " +(i+1)+":");
	    	tenhp[i]=sc.nextLine();
	    	System.out.println("Nhap diem hoc phan :");
	    	diemhp[i]=sc.nextLine();
	    }
	}
	public void in()
	{
		System.out.println("[" + mssv +", " + hten + ", " + nsinh+ ", " );
		for(int i=0; i<n ; i++){
			System.out.println(tenhp[i] + ": " + diemhp[i]+" ");
			System.out.println("]");
		}
	}
	public String toString(){
		String s= ("[" + mssv +", " + hten + ", " + nsinh+ ", " );
		for(int i=0; i<n ; i++){
			s+=(tenhp[i] + ": " + diemhp[i]+" ");
		}
		s+=("]");
		return s;
	}
	public float dtb(){
		float diemtb=0;
		for(int i=0; i<n; i++)
		{
			switch(diemhp[i]){
			case "A": 
				diemtb+= 4.0f;
				break;
			case "B+":
				diemtb+=3.5f;
				break;
			case "B":
				diemtb+=3.0f;
				break;
			case "C+":
				diemtb+=2.5f;
				break;
			case "C":
				diemtb+=2.0f;
				break;
			case "D+":
				diemtb+=1.5f;
				break;
			case "D":
				diemtb+=1.0f;
				break;
			case "F":
				diemtb+=0.0f;
				break;
		}
			
	}
		return (float) diemtb/n;
	
}
	 public void dkhp(String mon){
		if(n<60){
			tenhp[n]=mon;
			diemhp[n]="F";
		}
		n++;
	 }
	 public void xoahp(String m){
		 int i;
		 for( i=0; i<n; i++)
		 {
			 if(tenhp[i].equals(m))break;
		 }
		 if(i<60){
			 for(int j=i;j<n;j++)
			 {
				 tenhp[j]=tenhp[j+1];
				 diemhp[j]=diemhp[j+1];
			 }
			 n--;
		 }
		 else System.out.println("Khong tim thay mon can xoa");
	 }
	 public String hoten(){
		 return hten;
	 }
	 public String layten()
	 {
		 String ten=hten;
		 ten.trim();
		 return ten.substring(ten.lastIndexOf(" ")+1);
	 }
}