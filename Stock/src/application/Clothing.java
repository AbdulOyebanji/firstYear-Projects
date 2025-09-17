package application;

public class Clothing extends Product
{
    // instance variables - replace the example below with your own
    private String typeClothing;
    private String size ;
    private String colour ;

    private int numOfStock;
    

    

    /**
     * Constructor for objects of class equipment
     */
    public Clothing()
    {
        // initialise instance variables
        super();
        this.typeClothing = " ";
        this.size = " ";
        this.colour = " ";
        
    }
    
    public Clothing(  int stock,String brand,double price, String name,String typeClothing, String size,String colour){
        super(name,stock,brand,price);
        
        this.typeClothing = typeClothing;
        this.size= size;
        this.colour = colour;
        
        
    }
    
    public String gettypeClothing(){
        return this.typeClothing;
    }
    
   
    
    public String getsize(){
        return this.size;
    }

    public String getcolour(){
        return this.colour;
    }
    
   
  
    
    
    
    public void settypeClothing(String typeClothing){
        this.typeClothing = typeClothing;
    
    }
    
    public void setsize(String size){
        this.size = size;
    
    }
    
    public void setcolour(String colour){
        this.colour = colour;
    
    }
    
    
    
    public String toString(){
        String sentence = " ";
        sentence = super.toString() + " " + "Type:" + this.typeClothing + " "+ "Size:"+ this.size+ " " + "Colour:" + this.colour;
        return sentence;
    }
    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    
}