package javabasics;

public class Demo29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//arrays
		// int [] marks = new int[9];  1st type
		int [] marks= {44,89,11,678,4,9};   //type 3 
		/*System.out.println(marks.length);
		System.out.println(marks[4]);
		//for displaying whole array elements 
		for (int i=0;i<marks.length;i++) {
			System.out.println(marks[i]);
		}*/
		//for reverse order 
		for (int i=marks.length-1;i>=0;i--) {
			System.out.println(marks[i]);
		}
		
		System.out.println("print array using for each loop");
		for (int element :marks) {
			System.out.println(element);
		}
		
		
		//print 2-D arrays 
		System.out.println("2-D arrays");
		int [] [] flats =new int [2][3];

		flats[0][0]=101;
		flats[0][1]=102;
		flats[0][2]=103;
		flats[1][0]=104;
		flats[1][1]=105;
		flats[1][2]=106;
		
		for (int i=0;i<flats.length;i++) {
			for(int j=0;j<flats[i].length;j++) {
				System.out.print(flats[i][j]);
				System.out.print(" ");
			}
			System.out.println(" ");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
