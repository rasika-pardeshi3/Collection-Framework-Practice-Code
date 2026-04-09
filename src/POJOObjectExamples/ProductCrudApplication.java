package POJOObjectExamples;

import java.util.*;
import java.lang.*;

public class ProductCrudApplication {

	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		do {
			Scanner xyz = new Scanner(System.in);
			System.out.println("1:Add New Product");
			System.out.println("2:View All Products");
			System.out.println("3:Search Product By Id");
			System.out.println("4:Delete Product By Id");
			System.out.println("5:Update Product By Id");
			System.out.println("Enter your choice");
			int choice = xyz.nextInt();
			switch (choice) {
			case 1:
				xyz.nextLine();
				System.out.println("Enter name id and price of product");
				String name = xyz.nextLine();
				int id = xyz.nextInt();
				int price = xyz.nextInt();
				Product p1 = new Product(name, id, price);
				boolean b = al.add(p1);
				if (b) {
					System.out.println("Product Added Successfully............");
				} else {
					System.out.println("Some problem is there...................");
				}
				break;
			case 2:
				for (Object obj : al) {
					Product p = (Product) obj;
					System.out.println(p.getId() + "\t" + p.getName() + "\t" + p.getPrice());
				}
				break;
			case 3:
				System.out.println("enter id for search product");
				int userid = xyz.nextInt();
				boolean flag = false;
				for (Object obj : al) {
					Product p = (Product) obj;
					if (p.getId() == userid) {
						flag = true;
						break;
					}
				}
				if (flag) {
					System.out.println("Product found");
				} else {
					System.out.println("Product not found");
				}
				break;
			case 4:
				System.out.println("enter id for search product");
				userid = xyz.nextInt();
				flag = false;
				for (Object obj : al) {
					Product p = (Product) obj;
					if (p.getId() == userid) {
						int index = al.indexOf(p);
						if (index != -1) {
							al.remove(index);
							flag = true;

						}
					}
				}
				if (flag) {
					System.out.println("Product Deleted successfully");
				} else {
					System.out.println("Product not found");
				}
				break;
			case 5:
				System.out.println("enter id for search product");
				userid = xyz.nextInt();
				xyz.nextLine();

				System.out.println("Enter new product details");
				String newName = xyz.nextLine();
				int newPrice = xyz.nextInt();
				Product p2 = new Product(newName, userid, newPrice);
				flag = false;
				for (Object obj : al) {
					Product p = (Product) obj;
					if (p.getId() == userid) {
						int index = al.indexOf(p);
						if (index != -1) {
							al.set(index, p2);
							flag = true;

						}
					}
				}
				if (flag) {
					System.out.println("Product Updated successfully");
				} else {
					System.out.println("Product not found");
				}
				break;
			default:
				System.out.println("Wrong choice");
			}
		} while (true);
	}
}
