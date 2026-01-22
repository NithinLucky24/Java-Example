package Nithin;
import java.util.Scanner;
public class demo11 {

	public static void main(String[] args) {
		System.out.println("Enter a number");
		int n = new java.util.Scanner(System.in).nextInt();
		int t = n, sum=0;
		while(t!=0) { int d=t%10; sum += d*d*d; t/=10; }
		System.out.println(sum==n? "Armstrong" : "Not Armstrong");
		}

	}


