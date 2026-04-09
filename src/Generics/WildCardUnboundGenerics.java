package Generics;

import java.util.ArrayList;
import java.util.List;
class Sum
{


	void calSum(List<?>list)
	{
		for(Object val:list)
		{
			System.out.println(val);
		}
	}
}

public class WildCardUnboundGenerics {

	public static void main(String[] args) 
	{
		Sum s=new Sum();
		System.out.println("Integer Data is ");
		List<Integer>list=new ArrayList<Integer>();
		list.add(100);
		list.add(200);
		list.add(300);
		list.add(400);
		list.add(500);
		s.calSum(list);
		System.out.println("String Data is ");
		List<String>list1=new ArrayList<String>();
		list1.add("Rasika");
		list1.add("Anamika");
		list1.add("Bhakti");
		list1.add("Trupti");
		list1.add("Dimpal");
		s.calSum(list1);

	}

}
