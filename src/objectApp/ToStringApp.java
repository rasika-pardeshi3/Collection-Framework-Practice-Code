package objectApp;
import java.util.*;
class Employee
{
	private int id;
	private String name;
	private int sal;

	public void setId(int id)
	{
		this.id=id;
	}
	public int getId()
	{
		return id;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	public void setSal(int sal)
	{
		this.sal=sal;
	}
	public int getSal()
	{
		return sal;
	}
	public String toString()
	{
		return "["+id+","+name+","+sal+"]";
	}
}

public class ToStringApp {

	public static void main(String[] args) 
	{
		Employee emp1=new Employee();
		emp1.setId(1);
		emp1.setName("Rasika");
		emp1.setSal(60000);
		String str=emp1.toString();
		System.out.println(str);
		emp1.toString();
		

	}

}
