package javabasics;

public class Demo30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//ques

	/*	float [] marks= {77.9f,45.7f,89.4f,65.1f,90.8f};
		float sum=0;
		for(float element:marks) {
			sum+=element;
		}
		
		System.out.println("the value of sum is " + sum);*/
		
		
		
		
		/*
		float [] marks= {77.9f,45.7f,89.4f,65.1f,90.8f};
		float num=45.7f;
		boolean inarray=false;
		for(float element:marks) {
			if (num==element) {
				inarray=true;
				break;
			}
			
		}
		if(inarray) {
			System.out.println("the value is present in array");
		}
		else {
			System.out.println("the value is not present in array");
		}
		
		*/
		
		
	/*	
		float [] marks= {77.9f,45.7f,89.4f,65.1f,90.8f};
		float sum=0;
		for(float element:marks) {
			sum+=element;
		}
		
		System.out.println("the value of average marks is " + sum/marks.length);
		*/
		
	/*	int [][] mat1= { {1,2,3} ,
				          {4,5,6}};
		int [][] mat2= { {11,20,30} ,
		                 {47,52,61}};
		
		int [][] result= { {0,0,0} ,
		          {0,0,0}};
	
	for (int i=0;i<mat1.length;i++) {
		for(int j=0;j<mat1[i].length;j++) {
		System.out.format("setting value for i=%d , j=%d\n", i,j);	
		result[i][j]=mat1[i][j]+mat2[i][j];
		}
	}
	
	for (int i=0;i<mat1.length;i++) {
		for(int j=0;j<mat1[i].length;j++) {
		System.out.print(result[i][j] + " ");	
		result[i][j]=mat1[i][j]+mat2[i][j];
		}
		System.out.println(" ");
	}
	
	*/
	/*	//reverse an array
		int [] arr= {1,2,3,4,5,6};
		int l=arr.length;
		int n=Math.floorDiv(l, 2);
		int temp;
		for (int i=0;i<n;i++) {
			//swap a[i] and a[l-1-i]
			//here we r swapping 2 nos 
			//a b temp 
			temp=arr[i];
			arr[i]=arr[l-1-i];
			arr[l-1-i]=temp;
		}
	
	// |4| |3| ||
	for(int element :arr) {
		System.out.print(element + " ");
	}
	*/
	//find max element
	 /*int [] arr= {1,2,4,5,6,3};
	int max=0;
	for(int e:arr) {
		max=e;
	}
	System.out.println("the value of the max element" + " " + max);
	
	
	
	
	int [] arr1= {33,4,56,90,1,44};
	int min=arr[0];
	for (int e : arr) {
        if (e < min) {
            min = e;
	}
	}
	System.out.println("the value of the mini element"+ " "+min);
	
	*/
	
	//if an array is sorted or not
		boolean isSorted=true;
	int [] arr= {11,44,60,90,100,234};
	
	for(int i=0;i<arr.length-1;i++) {
		if (arr[i]>arr[i+1]) {
			isSorted = false;
			break;
		}
	}
	if (isSorted) {
		System.out.println("sorted array");
	}
	else {
		System.out.println("not sorted");
	}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
