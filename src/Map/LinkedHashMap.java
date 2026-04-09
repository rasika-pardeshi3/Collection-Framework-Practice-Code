package Map;
import java.util.*;

public class LinkedHashMap 
{
	public static void main(String args[])
	{
		LinkedHashMap<String,LinkedHashMap<Integer,String>> map=new LinkedHashMap<String,LinkedHashMap<Integer,String>>();
		LinkedHashMap<Integer,String> map=new LinkedHashMap<Integer,String>();
		map.put(1,"Ram");
		map.put(2,"sham");
		map.put(5, "Sita");
		map.put(3, "Rajesh");
		Set<Map.Entry<Integer, String>> entrySet=map.entrySet();
		for(Map.Entry<Integer, String> m:entrySet)
		{
			System.out.println(m.getKey()+"\t"+m.getValue());
	}

	
	}

}
