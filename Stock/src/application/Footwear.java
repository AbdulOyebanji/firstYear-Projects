package application;

public class Footwear extends Product
{
    // instance variables - replace the example below with your own
    private String gender;
    private int size;
    private String material;
    
    

    /**
     * Constructor for objects of class Footwear
     */
    public Footwear()
    {
        // initialise instance variables
        super();
        this.gender = " ";
        this.material = " " ;
        this.size = 0;

        
    }
    
    public Footwear( String name,int stock,String brand,double price,String gender, String material,int size){
        super(name,stock,brand,price);
        this.gender = gender;
        this.material = material;
        this.size = size;
        
        
    
    }
    
    public String getgender(){
        return this.gender;
        
        
    
    }
    
    public  String material(){
        return this.material;
    }
    
    public int getsize (){
        return this.size;
    
    }
   
    
    public void setgender(String gender){
        this.gender = gender;
    
    }
    
    public void setmaterial( String material){
        this.material = material;
    
    }
    
    public void setsize (int size){
        this.size = size;
    
    }
  
    
    
    public String toString(){
        String sentence = " " ;
        sentence = super.toString() + " " + "Material:" + this.material + " "+ "Gender:" + this.gender+ " " + "Size:" + this.size;
        return sentence;
    
    }

           /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
