package javabasics;

public class Demo33 {
	//varaible arguments
			static int sum(int ...arr) {
				//available as int [] arr
				int result=0;
				for(int a: arr) {
					result+=a;
					
				}
				return result;
			}
			
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("the sum of 21 ,56 is: " + sum(21,56));
		System.out.println("the sum of 55,69,100,34 is : " + sum(55,69,100,34));
		System.out.println("the sum of nthg is : " + sum());
		
		//in this one we can give 0 arguments or 1 or more 
		//but in bar or 2 int , one value has to be given
	//eg-	static int sum(int a ,int ...arr)
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
