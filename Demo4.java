package javabasics;
import java.util.Scanner;


public class Demo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//percentage calculator 
		
		Scanner sc=new Scanner (System.in);
		System.out.println("enter your marks of maths out of 100");
		float m1= sc.nextFloat();
		System.out.println("enter your marks of science out of 100");
		float m2= sc.nextFloat();
		System.out.println("enter yoour marks of ss out of 100");
		float m3 = sc.nextFloat();
		System.out.println("enter your marks of hindi out of 100");
		float m4= sc.nextFloat();
		System.out.println("enter your marks of english out of 100");
		float m5 = sc.nextFloat();
		float perc= (m1 + m2+ m3 + m4+ m5)/500 *100;
		
		System.out.print("ur percentage = ");
		System.out.print(perc );
		
		
		
		// percentage of 80 marks 
		System.out.println("enter your marks of maths out of 80");
		float p1= sc.nextFloat();
		System.out.println("enter your marks of science out of 80");
		float p2= sc.nextFloat();
		System.out.println("enter yoour marks of ss out of 80");
		float p3 = sc.nextFloat();
		System.out.println("enter your marks of hindi out of 80");
		float p4= sc.nextFloat();
		System.out.println("enter your marks of english out of 80");
		float p5 = sc.nextFloat();
		float perc80= (p1 + p2+ p3 + p4+ p5)/400 *100;
		
		System.out.print("ur percentage = ");
		System.out.println(perc80 );
		System.out.println("thanks for using this , have a good day ahead ^^ ");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
