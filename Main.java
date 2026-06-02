import java.util.*;
class Product {
	int id;
	String name;
	double price;

	Product(int id, String name, double price) {
		this.id = id;
		this.name = name;
		this.price = price;
	}
}
public class Main {
	public static void main(String[] args) {
				//product_id,product_name
		HashMap<Integer, Product> products = new HashMap<>();
				//product_id,product_quantity
		HashMap<Integer, Integer> cart = new HashMap<>();
		Scanner sc=new Scanner(System.in);
		while(true) {
			System.out.println("1.Add product");
			System.out.println("2.Display product");
			System.out.println("3.Add product to cart");
			System.out.println("4.Remove product from cart");
			System.out.println("5.Display cart");
			System.out.println("6.Calculate total bill");
			System.out.println("7.Exit");
			System.out.print("Choice:");
			
			int choice=sc.nextInt();
			switch(choice) {
			
			
			case 1:
				System.out.print("Enter ID:");;
				int id=sc.nextInt();
				sc.nextLine();
				System.out.print("Enter name:");
				String name=sc.nextLine();
				System.out.print("Enter price:");
				double price=sc.nextDouble();
				
				if(products.containsKey(id)) {
					System.out.println("Product is already exist");
					System.out.println("----------------------------------------------------------------------------------");
				}
				else if(price<0) {
					System.out.println("Invalid");
					System.out.println("----------------------------------------------------------------------------------");
				}
				else {
					products.put(id, new Product(id, name, price));
					System.out.println("Product addeed");
					System.out.println("----------------------------------------------------------------------------------");
				}
				break;
				
				
			case 2:
				if(products.isEmpty()) {
					System.out.println("No product");
					System.out.println("----------------------------------------------------------------------------------");
				}
				else {
					System.out.println("\nAvailable products");
					for(Product p:(products.values())) {
					System.out.println(p.id+"|"+p.name+"|"+p.price);
					System.out.println("----------------------------------------------------------------------------------");
					}
				}
				break;
				
				
			case 3:
				System.out.println("Enter product id:");
				int pro_id=sc.nextInt();
				System.out.println("Enter quantity:");
				int quan=sc.nextInt();
				if(!products.containsKey(pro_id)) {
					System.out.println("Product not found");
					System.out.println("----------------------------------------------------------------------------------");
				}
				else if(quan<=0) {
					System.out.println("Invalid quantity");
					System.out.println("----------------------------------------------------------------------------------");
				}
				else {
					cart.put(pro_id,cart.getOrDefault(pro_id,0)+quan);
					System.out.println("Added to cart");
					System.out.println("----------------------------------------------------------------------------------");
				}
				break;
				
				
			case 4:
				System.out.println("Enter product id");
				int rem_pro_id=sc.nextInt();
				if (!cart.containsKey(rem_pro_id)) {
                    System.out.println("Product not in cart!");
                } else {
                    cart.remove(rem_pro_id);
                    System.out.println("Removed successfully");
                    System.out.println("----------------------------------------------------------------------------------");
                }
				break;
				
			case 5:
				if (cart.isEmpty()) {
                    System.out.println("Cart is empty!");
                    System.out.println("----------------------------------------------------------------------------------");
                } else {
                    System.out.println("\nCart Details:");
                    for (Integer cart_id : cart.keySet()) {
                    	Product p=products.get(cart_id);
                        int quantity=cart.get(cart_id);
                        double subtotal=p.price*quantity;
                        System.out.println(p.name+"|Price: "+p.price);
                        System.out.println("Qty: "+quantity);
                        System.out.println("Subtotal: "+ subtotal);
                        System.out.println("----------------------------------------------------------------------------------");
                    }
                }
                break;
                
                
			case 6:
				double total = 0;

                for (Integer tid : cart.keySet()) {
                    Product p = products.get(tid);
                    int quantity = cart.get(tid);
                    total += p.price * quantity;
                }

                System.out.println("Total Bill: " + total);
                System.out.println("----------------------------------------------------------------------------------");
                break;

            case 7:
                System.out.println("Exiting...");
                System.out.println("----------------------------------------------------------------------------------");
                return;

            default:
                System.out.println("Invalid choice!");
                System.out.println("----------------------------------------------------------------------------------");	
			}
		}
	}
}
