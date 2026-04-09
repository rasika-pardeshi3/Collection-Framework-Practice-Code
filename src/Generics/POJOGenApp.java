package Generics;

import java.util.ArrayList;

class Data
 {
	 private int id;
	 private String name;
	 private float per;
	 public Data(int id,String name,float per)
	 {
		 this.id=id;
		 this.name=name;
		 this.per=per;
	 }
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
	 public void setPer(float per)
	 {
		 this.per=per;
	 }
	 public float getPer()
	 {
		 return per;
	 }
	 }

public class POJOGenApp {

	public static void main(String[] args)
	{
	ArrayList<Data> al=new ArrayList<Data>();
	Data d1=new Data(1,"Rasika",12.4f);
	Data d2=new Data(2,"Samiksha",2.2f);
	al.add(d1);
	al.add(d2);
	System.out.println("Display Data");
	for(Data d:al)
	{
		System.out.println(d.getId()+"\t"+d.getName()+"\t"+d.getPer());
	}
	

	}

}
