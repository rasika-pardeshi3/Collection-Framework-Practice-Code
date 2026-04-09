package objectApp;

import java.util.*;
class Test
{
	public void show()
	{
		System.out.println("I am user show method");
	}
	public void finalize()
	{
		System.out.println("I am finalize method");
	}
}
public class Finalize {

	public static void main(String[] args) 
	{
	Test t1=new Test();
	t1.show();
	t1=null;
	System.gc();

	}

}
