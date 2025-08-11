package Assignment_4;
import java.util.*;
public class fibanocciSeries {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a=0,b=1,fib;
		if(n>=1) {
			
			System.out.println(a+" ");
		}
	    if(n>=2) {
			
			System.out.println(b+" ");
		}
		
			for(int i=3;i<=n;i++) {
				fib=a+b;
				System.out.println(fib+" ");
				a=b;
				b=fib;
				
			}
		
		
	}

}
