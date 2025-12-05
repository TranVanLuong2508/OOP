package lab1;

public class TongDaySo {
	public static void main (String args[]){
		double S=0,n, max=Double.MIN_VALUE;
		for(int i=0; i<args.length; i++){
		try {
			n=Double.parseDouble(args[i]);
		}
		catch(Exception ex){
			n=0;
		}
	S=S+n;
	if(max < n) max=n ;
	}
		System.out.println("Sum" + S +",max" + max);
}
}
