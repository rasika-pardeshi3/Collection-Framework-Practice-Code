package CollectionClasses;
import java.util.*;
import java.util.ArrayList;
class Employee
{
	private String name;
	private int id;
	private int sal;
    
		
	public Employee(String name, int id, int sal) 
	{
		this.name=name;
		this.id=id;
		this.sal=sal;
	}
	public void setName(String name)
	{
	this.name=name;
	}
    public String getName()
    {
    	return name;
    }
    public void setId(int id)
    {
    	this.id=id;
    }
    public int getId()
    {
    	return id;
    }
    public void setSal(int sal)
    {
    	this.sal=sal;
    }
    public int getSal()
    {
    	return sal;
    }
    public class EmployeeSortingApp {

	public static void main(String[] args) 
	{
	ArrayList al=new ArrayList();
	al.add(new Employee("ABC",1,20000));
	al.add(new Employee("MNO",4,37000));
	al.add(new Employee("PQR",3,40000));
	al.add(new Employee("STV",5,80000));
	al.add(new Employee("XYZ",2,26000));
	System.out.println("Display the Employee data");
	for(Object obj:al)
	{
		Employee e=(Employee)obj;
		System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getSal());
	}
	Collections.sort(al);
	System.out.println("Display Employeee Data");
	for(Object obj:al)
	{
		Employee e=(Employee)obj;
		System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getSal());
	}
	}
    }
}

	
	

	


