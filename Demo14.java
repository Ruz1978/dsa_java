package javabasics;

public class Demo14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	// prog 3 of exer 3
		String letter = "Hello <|name|> , thnks for the invitation ";
		letter = letter.replace("<|name|>"," keshav");
		System.out.println(letter);
		
		
		//prog 4 double nd triple spaces detecting
		String fy="i have so    many  space   maybe double  or   triple";
		System.out.println(fy.indexOf("  "));
		System.out.println(fy.indexOf("   "));
		
	
	
	// prog 5 adding tab and printing in diff lines
		String letters= "hey there, \n\t  glad to see u here \n \t nice metting u \n see ya";
		System.out.println(letters);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}

}
