package application;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
/**
 * Write a description of class Driver here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Driver
{
    // instance variables - replace the example below with your own
    ArrayList<Product> list;

    /**
     * Constructor for objects of class Driver
     */
    public Driver()
    {
        // initialise instance variables
        list = new ArrayList<Product>();
        String password;
        Scanner scan = new Scanner(System.in);
        int option, custOption,staffOption;

        System.out.println(" Welcome to Sports Lifestyle ");
        String name;

        do{
            System.out.println(" 1. Customer Menu");
            System.out.println(" 2. Staff Menu");
            System.out.println(" 3. Exit system");
            System.out.println(" Enter menu option");
            option  = scan.nextInt();
            scan.nextLine();

            if(option ==1){
                do{
                    custOption = customerMenu();

                    if(custOption==1){
                        displayClothing();

                    }else if(custOption ==2){
                        displayFootwear();

                    }else if(custOption ==3){
                        getName1();

                    }else if(custOption==4){
                        getName2();

                    }else if(custOption==5){
                        personalfeature();
                    }

                }while(custOption !=6);
            }else if(option ==2){
                do{
                    staffOption = staff();
                    if(staffOption==1){
                        inputClothing();

                    }else if(staffOption ==2){
                        inputFootwear();
                    }else if(staffOption == 3){
                        updateStock1();

                    }

                }while(staffOption !=4);

            }

        }while(option !=3);
    }

    public int customerMenu(){
        int selection = 0;
        Scanner scan = new Scanner(System.in);

        System.out.println("1. Display all clothing for sale");
        System.out.println("2. Display all Footwear for sale");
        System.out.println("3. Buy one or more clothes");
        System.out.println("4. Buy one or more shoes");
        System.out.println("5. Chance to win free t-shirt1");
        System.out.println("6. Exit System");
        System.out.println("Enter your selection");
        selection = scan.nextInt();
        scan.nextLine();

        do{
            if(selection>6 ||selection <=0){
                System.out.println("Enter a valid menu option between 1-5:");
                selection= scan.nextInt();
                scan.nextLine();

            }

        }while(selection >6  || selection<=0  );

        return selection;

    }

    public void displayClothing(){
        boolean found = false ;
        for(Product c:list){

            if(c instanceof Clothing){
                found =true;
                System.out.println(c.toString());

                found = true;
            }      

        }

        if(!found){
            System.out.println("There are no Clothes right now sorry");

        }
    }

    public void displayFootwear(){
        boolean found = false;
        for(Product c:list){

            if(c instanceof Footwear){
                found = true;
                System.out.println(c.toString());

            }

        }

        if(!found){
            System.out.println("No footwear found in the product list.");

        }

    }

    public void getName1(){
        Scanner scan= new Scanner(System.in);
        boolean found = false;
        int Quantity;
        int newStock;
        int stock;
        String n;
        String sentence;

        boolean listEmpty = list.isEmpty();

        if (listEmpty) {
            System.out.println("There currently no clothes in stock sorry.");
            return;
        }

        System.out.println("Enter the name of the product");
        n = scan.nextLine();

        for(Product c:list){
            if(c.getName().equalsIgnoreCase(n)){

                if(c instanceof Clothing){
                    System.out.println("Enter the amount of" + " " + n + " " + "You wish to buy");
                    Quantity = scan.nextInt();
                    found = true;

                    if(Quantity > c.getstock()){
                        System.out.println("Sorry we do not have this many in stock"); 

                    }else if(Quantity <= c.getstock()){
                        System.out.println("You have successfully bought" + " " + n);

                        sentence= "Name:" + " " + n  + " " + "Quantity:" + Quantity;      
                        System.out.println(sentence);
                        newStock = c.getstock()-Quantity;
                    }

                }
                if(!found){
                    System.out.println(" Sorry we do not sell" + " " + n);

                }

            }
        }

        if(!found){
            System.out.println("There are currently no Clothes for sale at the moment sorry try again later");

        }

    }

    public void getName2(){
        Scanner scan= new Scanner(System.in);
        boolean found = false;

        int Quantity;
        int newStock;
        int stock;
        boolean listEmpty = list.isEmpty();
        String n;
        String sentence;

        if (listEmpty) {
            System.out.println("There currently no shoes in stock sorry.");
            return;
        }

        System.out.println("Enter the name of the product");
        n = scan.nextLine();

        for(Product c:list){
            if(c.getName().equalsIgnoreCase(n)){

                if(c instanceof Footwear){
                    System.out.println("Enter the amount of" + " " + n + " " + "You wish to buy");
                    Quantity = scan.nextInt();
                    found = true;

                    if(Quantity > c.getstock()){
                        System.out.println("Sorry we do not have this many in stock"); 

                    }else if(Quantity <= c.getstock()){
                        System.out.println("You have successfully bought" + " " + n);

                        sentence= "Name:" + " " + n  + " " + "Quantity:" + Quantity;      
                        System.out.println(sentence);
                    }

                }
            }
            if(!found){
                System.out.println(" Sorry we do not sell" + " " + n);

            }

        }

    }

    public void personalfeature(){
        Scanner scan = new Scanner(System.in);
        int guess;
        Random rand = new Random();
        int number = rand.nextInt(20);

        System.out.println(" Free Sports Lifestyle t-shirt:");

        System.out.println("Enter your guess between 1-20 to win a free t-shirt");
        guess = scan.nextInt();

        if(guess ==number){
            System.out.println("Congrtaulations! you won a free sports lifestyle t-shirt");

        }

        else if( guess!= number){
            System.out.println("Sorry you did not win the free t-shirt- correct number was" + " "+ number);

        }
    }

    
    public int staff(){
        Scanner scan = new Scanner(System.in);
        int selection=0;;
        String password;
        String ePassword;

        System.out.println("Enter the password");
        password = scan.nextLine();
        int count= 0;

        System.out.println("Enter the employee password");
        ePassword = scan.nextLine();

        while(!ePassword.equalsIgnoreCase(password)){
            System.out.println("Sorry wrong password enter the employee password");
            ePassword = scan.nextLine();
            count = count + 1;

            if(count >1){
                System.out.println("Too many tries you have returned to the main menu");

            }
        }
        if(ePassword.equalsIgnoreCase(password)){
            System.out.println("Welcome to the Staff menu");
            System.out.println("1. Add new Clothes to the stock list");
            System.out.println("2. Add new Shoes to the stock list");
            System.out.println("3. Update stock level for either clothes or shoes");
            System.out.println("4. Exit System");

            System.out.print("  Enter your selection");
            selection = scan.nextInt();

        }

       
        return selection;
    }

            
            
    public void inputClothing(){
        Scanner scan = new Scanner(System.in);
        double price;
        int stock ;

        String brand;
        String type;
        String size;
        String colour;
        String name;

        System.out.println("Clothes:");
        System.out.println("Enter the clothes name");
        name = scan.nextLine();

        System.out.println("Enter the price");
        price = scan.nextDouble();
        scan.nextLine();

        System.out.println("Enter the amount of stock");
        stock = scan.nextInt();
        scan.nextLine();

        System.out.println("Enter the brand");
        brand = scan.nextLine();

        System.out.println("Enter the type of clothing");
        type = scan.nextLine();

        System.out.println("Enter the size of clothing");
        size = scan.nextLine();

        System.out.println("Enter the colour of the clothing");
        colour = scan.nextLine();

        Clothing clothes= new Clothing( stock,brand,price,name,type,size,colour);

        list.add(clothes);

    }

    public void inputFootwear(){
        Scanner scan = new Scanner(System.in);
        String brand;
        int price;
        int stock=0;
        String material;
        String gender;
        int size;

        String name;

        System.out.println("Shoes:");
        System.out.println("Enter the name of the shoe");
        name = scan.nextLine();

        System.out.println("Enter the brand");
        brand = scan.nextLine();

        System.out.println("Enter the amount of stock");
        stock = scan.nextInt();
        scan.nextLine();

        System.out.println("Enter the price");
        price = scan.nextInt();
        scan.nextLine();

        System.out.println("Enter the gender");
        gender = scan.nextLine();

        while(!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female")){
            System.out.println("Enter the gender");
            gender = scan.nextLine();

        }
        System.out.println("Enter the material");
        material = scan.nextLine();

        System.out.println("Enter the shoe size");
        size = scan.nextInt();

        Footwear shoes = new Footwear( name,stock, brand, price,gender,material,size);
        list.add(shoes);

    }

    public void updateStock1(){
        Scanner scan= new Scanner (System.in);
        String n;
        int stock;
        int cstock;

        boolean found = false;

        System.out.println("Enter the name of the product");
        n = scan.nextLine();

        for(Product p:list){

            if(p.getName().equalsIgnoreCase(n)){

                if(p instanceof Clothing) {
                    System.out.println("Enter the current stock:");
                    cstock = scan.nextInt();

                    System.out.println("Enter the new amount of stock");
                    stock = scan.nextInt();

                    System.out.println("We now have :" + (cstock + stock) + " " + "left in stock");

                }else if(p instanceof Footwear){
                    System.out.println("Enter the current stock:");
                    cstock = scan.nextInt();

                    System.out.println("Enter the new amount of stock");
                    stock = scan.nextInt();

                    System.out.println("We now have :" + (cstock + stock) + " " + "left in stock");

                }
            }

        }
        if(!found){
            System.out.println("we do not sell this item here");

        }

    }

}
