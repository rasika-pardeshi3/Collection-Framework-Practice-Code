package Generics;

import java.util.ArrayList;

public class SumGenApp {

	public static void main(String[] args) 
	{
	ArrayList<Integer>al=new ArrayList<Integer>();
	al.add(100);
	al.add(200);
	al.add(300);
	al.add(400);
	al.add(500);
	int sum=0;
	for(Integer val:al)
	{
		sum=sum+val;
	}
	System.out.println("Sum is "+sum);
	
		
	}

}
