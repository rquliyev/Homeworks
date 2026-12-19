package Homework5;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        Electronics electronics = null;
        Clothing clothing = null;
        boolean running = true;

        while (running){
            System.out.println("===== ONLINE SHOPPING SYSTEM =====");
            System.out.println("1 - Add Electronics info.");
            System.out.println("2 - Add Clothing info.");
            System.out.println("3 - Show Electronics details.");
            System.out.println("4 - Show Clothing details.");
            System.out.println("5 - String Operations.");
            System.out.println("0 - Exit.");

            System.out.println("Choose an option : ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 :
                    System.out.println("Enter electronics product name : ");
                    String name = scanner.nextLine();

                    System.out.println("Enter product code :");
                    String code = scanner.nextLine();

                    System.out.println("Enter a price :");
                    Double price = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("Enter warranty years : ");
                    Integer warrantyYears = scanner.nextInt();

                    scanner.nextLine();

                    electronics = new Electronics(name,code,price,warrantyYears);
                    System.out.println("Product was added succesfully ! ");
                    break;

                case 2 :
                    System.out.println("Enter clothing product name : ");
                    String name2 = scanner.nextLine();

                    System.out.println("Enter product code : ");
                    String code2 = scanner.nextLine();

                    System.out.println("Enter price : ");
                    Double price2 = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("Enter size : ");
                    String size = scanner.nextLine();

                    System.out.println("Enter material : ");
                    String material = scanner.nextLine();

                    clothing = new Clothing(name2,code2,price2,size,material);
                    System.out.println("Product was added succesfully ! ");
                    break;

                case 3 :
                    System.out.println("===== ELECTRONICS DETAILS =====");
                    System.out.println("Product name : " + electronics.getName());
                    System.out.println("Product code : " + electronics.getCode().toUpperCase());
                    System.out.println("Product price : " + electronics.getPrice());
                    System.out.println("Product warranty years : " + electronics.getWarrantyYears());
                    electronics.discountItems();
                    System.out.println("===============================");
                    break;

                case 4 :
                    System.out.println("===== CLOTHING DETAILS =====");
                    System.out.println("Product name : " + clothing.getName());
                    System.out.println("Product code : " + clothing.getCode().toUpperCase());
                    System.out.println("Product price : " + clothing.getPrice());
                    System.out.println("Size : " + clothing.getSize());
                    System.out.println("Material : " + clothing.getMaterial());
                    clothing.discountItems();
                    System.out.println("===============================");
                    break;

                case 5 :
                    System.out.println("===== STRING METHODS =====");

                    System.out.println("Does product name contain 'Lap'?");
                    System.out.println(electronics.getName().contains("Lap"));
                    System.out.println(clothing.getName().contains("Lap"));


                    System.out.println("Does product code start with 'PRD'?");
                    System.out.println(electronics.getCode().toUpperCase().startsWith("PRD"));
                    System.out.println(clothing.getCode().toUpperCase().startsWith("PRD"));


                    System.out.println("Product name length:");
                    System.out.println(electronics.getName().length());
                    System.out.println(clothing.getName().length());


                    System.out.println("Is size equal to 'LARGE'?");
                    System.out.println(clothing.getSize().equalsIgnoreCase("LARGE"));

                    System.out.println("===============================");
                    break;

                case 0 :
                    running = false;
                    System.out.println("Exiting program...");
                    break;

                default :
                    System.out.println("Invalid option ! Please try again !");
            }


        }
    }
}
