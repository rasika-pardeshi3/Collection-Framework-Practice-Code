package Generics;

import java.util.ArrayList;
import java.util.List;

class Sum
{
	void calSum(List<? extends Number> list)
	{
		for(Number val:list)
		{
			System.out.println(val);
		}
	}
}

public class UpperBoundGenerics {

	public static void main(String[] args) 
	{
		Sum s=new Sum();
		System.out.println("Integer Data is");
		List<Integer> list=new ArrayList<Integer>();
		list.add(100);
		list.add(200);
		list.add(300);
		list.add(400);
		s.calSum(list);
	}

}
