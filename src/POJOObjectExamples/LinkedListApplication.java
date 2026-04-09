package POJOObjectExamples;
import java.util.*;
public class LinkedListApplication {

	public static void main(String[] args) 
	{
		Stack s=new Stack();
		do {
			Scanner xyz = new Scanner(System.in);
			System.out.println("1:Insert");
			System.out.println("2:Delete");
			System.out.println("3:Display");
			System.out.println("4:Peek");
			System.out.println("Enter your choice");
			int choice = xyz.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Enter value in stack");
				int value = xyz.nextInt();
				s.push(value);
				System.out.println("Data Save In Stack Successfully.....");
				break;
			case 2:
				boolean b = s.isEmpty();
				if (b) {
					System.out.println("Stack is empty");
				} else {
					System.out.println("Removed data is " + s.pop());
				}
				break;
			case 3:
				b = s.isEmpty();
				if (b) {
					System.out.println("there is no data for fetching");
				} else {
					ListIterator li = s.listIterator(s.size());
					while (li.hasPrevious()) {
						Object obj = li.previous();
						System.out.println(obj);
					}
				}
				break;
			case 4:
				b = s.isEmpty();
				if (b) {
					System.out.println("Stack is empty");
				} else {
					System.out.println("Removed data is " + s.peek());
				}
				break;

			default:
				System.out.println("Wrong choice");
			}
		} while (true);
	}
}

		
	

	
