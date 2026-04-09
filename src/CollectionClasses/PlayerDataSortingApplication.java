package CollectionClasses;

import java.util.ArrayList;
import java.util.Collections;

class Player implements Comparable{
	private int id;
	private String name;

	Player(){
		
	}
	Player(String name,int id,int run)
	{
		this.name=name;
		this.id=id;
		this.run=run;
	}
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRun() {
		return run;
	}

	public void setRun(int run) {
		this.run = run;
	}

	private int run;

	@Override
	public int compareTo(Object o) {
		Player p1=(Player)o;
		if(this.run>p1.getRun()) {
			return 1;
		}
		else if(this.run<p1.getRun()) {
			return -1;
		}
		else {
		   return 0;
		}
	}

}


public class PlayerDataSortingApplication {

	public static void main(String[] args) 
	{
    ArrayList al = new ArrayList();
		
		al.add(new Player("ABC",1,10000));
		al.add(new Player("MNO",3,22000));
		al.add(new Player("PQR",2,3000));
		al.add(new Player("STV",4,12000));
		al.add(new Player("XYZ",5,45000));
		System.out.println("Display Player record without sorting");
		for(Object obj:al) {
			Player p=(Player)obj;
			System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getRun());
		}
		Collections.sort(al);
		System.out.println("Display Player record with sorting");
		for(Object obj:al) {
			Player p=(Player)obj;
			System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getRun());
		}
	}
}

	
