/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clothingmanagementsystem;
import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author RC_Student_lab
 */
public class ClothingManagementSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        //Arraylists for clothing system
        ArrayList<String> Clothes = new ArrayList<>();
        ArrayList<String> Customer = new ArrayList<>();
        ArrayList<Double> PrizeAmounts = new ArrayList<>();
        
        
        System.out.println("Wlecome to the Clothing System");
        System.out.println("===============================");
        
        int choice;
        
        do{
            System.out.println("=====Clothing Management System======");
            System.out.println("1. Add Clothing Item");
            System.out.println("2. Add Customer");
            System.out.println("3. Sell Clothing Item");
            System.out.println("4. Generate system report");
            System.out.println("5. Exit program");
            
            choice = scanner.nextInt();
            scanner.nextLine();
            
            
            switch(choice){
                case 1:
                    System.out.println("Add clothing code");
                    String Code = scanner.nextLine();
                    Clothes.add(Code);
                    System.out.println("Add clothing type(T-shirt, Pants and shorts, Dress, Shirt, Shoes):");
                    String Type = scanner.nextLine();
                    Clothes.add(Type);
                    System.out.println("Add clothing size(S,M,L,XL,XXL):");
                    String Size = scanner.nextLine();
                    Clothes.add(Size);
                    System.out.println("Enter prize of the item");
                    double Prize = scanner.nextDouble();
                    PrizeAmounts.add(Prize);
                    System.out.println("Clothing Item added");
                    
                   break;
                    
                case 2:
                    System.out.println("Add Customer name");
                    String Name = scanner.nextLine();
                    Customer.add(Name);
                    System.out.println("Add customer ID");
                    String ID = scanner.nextLine();
                    Customer.add(ID);
                    System.out.println("Customer added");
                    
                    break;
                    
                case 3:
                    System.out.println("Enter Customer ID");
                    String CustomerID = scanner.nextLine();
                    Customer.contains(CustomerID);
                    System.out.println("Enter Clothing code");
                    String ClothingCode = scanner.nextLine();
                    Clothes.contains(ClothingCode);
                    
                    Customer buyer = findCustomer(CustomerID);
                    Clothes Item = findClothing(ClothingCode);
                    
                    if(buyer != null && Item != null && Item.sold()){
                        Item.Sell();
                        buyer.BuyItem();
                        System.out.println("Sale processed:" + Item.getType() + Item.getSize() );
                    }else{
                        System.out.println("Sale process failed. Item may not be available");
                    }
                    break;
                    
                case 4:  
                    System.out.println("======Clothing Store Report======"); 
                    System.out.println("\nSummary:");
                    System.out.println("Total Items:" + Clothes.size());
                {
                    String soldCount = null;
                    System.out.println("Sold Items:" + soldCount);
                }
                {
                    int soldCount = 0;
                    System.out.println("Available Items:" + (Clothes.size() - soldCount));
                }
                {
                    String Revenue = null;
                    System.out.println("Total Revenue: R" + Revenue);
                }
                    
                    break;



                    
                case 5:
                    System.out.println("Exiting the Application...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again later");        
            }
            
        } while(choice !=5);
        
    }
    
    
    private static void GenerateReport(){
        System.out.println("=====Clothing Store Report 2025=====");
        
        int soldCount = 0;
        double Revenue = 0;
        
        System.out.println("Clothing Items:");
        Iterable<Clothes> Clothes = null;
        for(Clothes Item: Clothes){
            System.out.println("-" + Item.getCode() + "|" + Item.getType() + "(" + Item.getSize() + ")" + ") | R" + Item.getPrize() + (Item.sold() ? "[Sold]" : "[Available"));
            if(Item.sold()){
                soldCount++;
                Revenue += Item.getPrize();
            }
        }
    }

    private static Customer findCustomer(String CustomerID) {
        //find a customer by ID
        Iterable<Customer> Customers = null;
        for(Customer buyer: Customers){// for loop to go through all the customers
            if(buyer.getID().equalsIgnoreCase(CustomerID)){
                return buyer;//Customer is found
            }
        }
        return null;// the customer is not found
    }

    private static Clothes findClothing(String ClothingCode) {
        Iterable<Clothes> ClothingItem = null;
        //find a clothing item by its code
        for(Clothes Item: ClothingItem){//for loop to go through all the clothing
            if(Item.getCode().equalsIgnoreCase(ClothingCode)){
                return Item;//the item is found
            }
        }
        return null;// the item is not found
    }
       
   }
