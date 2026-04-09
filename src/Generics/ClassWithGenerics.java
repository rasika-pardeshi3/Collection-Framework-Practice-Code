package Generics;
class Test<E>
{
	void show(E e)
	{
		System.out.println("Value is "+e);
	}
}

public class ClassWithGenerics {

	public static void main(String[] args)
	{
		Test <Integer>t=new Test<Integer>();
		t.show(200);
		t.show(400);
		t.show(500);
	}

}
