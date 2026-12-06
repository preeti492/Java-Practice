package pre.dec3;

import java.util.Scanner;

public class Restaurantmanagement {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		 	int choice;
	        int quantity;
	        int totalBill = 0;
	        int discount = 0;
		System.out.println("-----Restaurant Management-----");
		do {
			System.out.println("1. Display food menu");
			System.out.println("2. Place Food Order");
			System.out.println("3. Calculate Total Bill");
			System.out.println("4. Apply discount");
			System.out.println("5. Cancel order");
			System.out.println("6.Exit");
			System.out.println("Enter your choice:");
			choice=sc.nextInt();
			
			switch(choice){
				case 1:
					System.out.println("----Food Menu----");
					System.out.println("1.Chocolate Icecream   Rs75");
					System.out.println("2.Oreo Crushed    Rs90");
					System.out.println("3 Peanut Butter   Rs100");
					System.out.println("4.Custurd Creamy  Rs80");
					System.out.println("5.Vanilla mix   Rs50"+"\n");
					break;
					
				case 2:
					System.out.println("\n"+"Place Food order");
					System.out.println("1.Chocolate Icecream");
					System.out.println("2.Oreo Crushed");
					System.out.println("3.Peanut Butter");
					System.out.println("4.Custurd Creamy");
					System.out.println("5.Vanilla mix");
					System.out.println("Enter your choice:");
					int fChoice = sc.nextInt();
					System.out.print("Enter Quantity: ");
                    quantity = sc.nextInt();
             
					if(quantity<=0) {
						System.out.println("Invalid choice!!!");
						break;
					}
					switch(fChoice) {
					case 1:
						totalBill += 75 * quantity;
                        System.out.println("Chocolate Icecream Ordered Successfully!"+"\n");
                        break;
					case 2:
						totalBill += 90 * quantity;
                        System.out.println("Oreo Crushed Ordered Successfully!"+"\n");
                        break;
					case 3:
						totalBill += 100 * quantity;
                        System.out.println("Peanut Butter Ordered Successfully!"+"\n");
                        break;
					case 4:
						totalBill += 80 * quantity;
                        System.out.println("Custurd Creamy Ordered Successfully!"+"\n");
                        break;
					case 5:
						totalBill += 50 * quantity;
                        System.out.println("Vanilla mix Ordered Successfully!"+"\n");
                        break;
					default:
                        System.out.println("Invalid Food Order!");
					}
					break;
				 case 3:
	                    System.out.println("\nYour Total Bill is: Rs." + totalBill+"\n");
	                    break;
				 case 4:
	                    if (totalBill >= 100) {
	                        discount = totalBill * 5 / 100;
	                        System.out.println("5% Discount Applied!");
	                        System.out.println("Discount Amount: Rs." + discount);
	                        System.out.println("Final Bill: Rs." + (totalBill - discount)+"\n");
	                    } else {
	                        System.out.println("Sorry! Minimum order should be Rs.100.");
	                    }
	                    break;
				 case 5:
	                    totalBill = 0;
	                    discount = 0;
	                    System.out.println("Order Cancelled Successfully!!!"+"\n");
	                    break;

	                case 6:
	                    System.out.println("Thank You for Visiting!");
	                    System.out.println("Please Visit Again!");
	                    break;

	                default:
	                    System.out.println("Invalid Choice! Please Try Again.");
			}
					
		}
		while(choice!=6);

		}

}
