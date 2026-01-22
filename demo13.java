package Nithin;
import java.util.Scanner;
public class demo13{
	
	static boolean isPrime(int n) {
		if(n<2) return false;
		for(int i=2;i*i<=n;i++) if(n%i==0)return false;
		return true;
	}
	public static void main(String[] args) {
		int n = new java.util.Scanner(System.in).nextInt();
		for(int i=2;i<=n;i++) if(isPrime(i))System.out.print(i+"");
	}
}


