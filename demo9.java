package Nithin;
import java.util.Scanner;
public class demo9 {

	public static void main(String[] args) {
		int n = new java.util.Scanner(System.in).nextInt();
		int rev = 0;
		while(n!=0) { rev = rev*10 + n%10; n/=10;}
		System.out.println(rev);

	}

}
