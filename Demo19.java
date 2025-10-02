package javabasics;
import java.util.Scanner;
public class Demo19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Scanner sc = new Scanner(System.in);
	String website = sc.next();
	if (website.endsWith(".org")) {
			System.out.println("this is an organization website ");
	}
		
	else if (website.endsWith(".com")) {
	System.out.println("this is a commercial website");
	}
		
	else if (website.endsWith(".in")) {
		System.out.println("this is an indian website");
	}
		
		
		
		
		
		
		
		
		
		
		
	}

}
