package javabasics;
import java.util.Scanner;
public class Demo34 {
	// factorial
	//factorial(0)=1
	//factorial(n)=n* n-1*......1
	//factorial(5)=5x4x3x2x1 = 120
	//factorial(n)=n * factorial(n-1)
	static int factorial(int n) {
		if (n==0 || n==1) {
			return 1;
		}else {
			return n * factorial(n-1);
		}
	}

	
	
	//fibonacci
	
	static int fibonacci(int n) {
		if(n<=1) {
			return n;
		}else {
			return fibonacci(n-1)+ fibonacci(n-2);
		}
	}
	
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//recursion 
		System.out.println("factorial ");
		int facto=4;
		System.out.println("the value of factorial 4 is : "+ factorial(facto));
		
		
		
	//fibonacci series 
		//first no =0 & secnd =1 always
		//fibonacci =fibonacci(n-1) + fibonacci(n-2)
		
		System.out.println("fibonacci series");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter ur no");
		int k=sc.nextInt();
		System.out.println("fibonacci series up to" + k + "terms");
		
		for(int i=0;i<k;i++) {
			System.out.println(fibonacci(i)+ " ");
		}
		
		
		sc.close();
		
		
		
		
		
		
		
		
		
	}

}
