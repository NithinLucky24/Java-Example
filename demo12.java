package Nithin;
import java.util.Scanner;
public class demo12 {

	public static void main(String[] args) {
		
	int n = new java.util.Scanner(System.in).nextInt();
	if(n<2) {System.out.println("Now prime");return;}
	for(int i=2;i*i<=n;i++) if(n%i==0) {System.out.println("Not Prime"); return;}
	System.out.println("Prime");
		

	}

}
