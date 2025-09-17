package application;


/**
 * Write a description of class product here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Product
{
    // instance variables - replace the example below with your own
    protected String brand;
    protected int stock;
    protected double price;
    protected String name;
    
    

    /**
     * Constructor for objects of class product
     */
    public Product()
    {
        // initialise instance variables
        this.name = " ";
        this.stock = 0;
        this.price = 0.00;
        this.brand = " ";
        
        
        
    }
    
    public Product(String name,int stock, String brand,double price){
        this.name = name;
        this.stock = stock;
        this.brand = brand;
        this.price = price;
        
        
    
    }
    
    public String getName(){
        return this.name;
    
    }
    
    public int getstock(){
        return this.stock;
    
    }
    
    public String getbrand(){
        return this.brand;
    
    }
    
    public double getprice(){
        return this.price;
    }
   
    public void setstock(int stock){
        this.stock = stock;
    
    }
    
    public void setprice(int price){
        this.price = price;
    
    }
    
    public void setbrand(String brand){
        this.brand = brand;
    
    }
    
    public void setName(String name){
        this.name = name;
    }
    
   
    
    public String toString(){
        String details;
        details = "Name:" + " "+ this.name + " " + "Brand:"+this.brand + " "  + "Stock:"+this.stock+ " "  +"Price:" + this.price;
        return details;
    }
    

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
   
}
