package Generics;
interface ABC<E>
{
	void show(E e);
	}
class MNO implements ABC<Integer>
{
	public void show(Integer e)
	{
		System.out.println("I am integer "+e);
	}
}
class PQR implements ABC<Float>
{
	public void show(Float e)
	{
		System.out.println("I am float "+e);
	}
}
class XYZ implements ABC<String>
{
	public void show(String e)
	{
		System.out.println("I am String "+e);
	}
}

public class InterfaceWithGenerics {

	public static void main(String[] args) 
	{
	MNO m= new MNO();
	m.show(100);
	PQR p=new PQR();
	p.show(12.4f);
	XYZ x=new XYZ();
	x.show("Rasika");

	}

}
