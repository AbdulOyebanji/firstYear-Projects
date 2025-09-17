package application;

import java.util.Scanner;
/**
 * Write a description of class Bookings here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Bookings
{
    // instance variables - replace the example below with your own
    private String bookingName;
    private String bookingEmailAddress;
    private String bookingday;
    private int bookingSeats;

    private String bookingAddress;
    


    /**
     * Constructor for objects of class Bookings
     */
    public Bookings()
    {
        // initialise instance variables
        this.bookingName = " ";
        this.bookingEmailAddress = " ";
        this.bookingday = " ";
        this.bookingSeats = 0;
        this.bookingAddress = " ";
        
        
        
    }
    
    public Bookings( int bookingSeats,String bookingName, String bookngEmailAddress,String bookingday, String bookingAddress){
     this.bookingName = bookingName;
     this.bookingday = bookingday;
     this.bookingEmailAddress = bookingEmailAddress;
     this.bookingSeats = bookingSeats;
     
     this.bookingAddress = bookingAddress;
        
    }
    
    
    public Bookings( int bookingSeats,String bookingName, String bookngEmailAddress, String bookingAddress){
     this.bookingName = bookingName;
     
     this.bookingEmailAddress = bookingEmailAddress;
     this.bookingSeats = bookingSeats;
    
     
        
    }
    
   
    
    public String getbookingAddress(){
        return this.bookingAddress = bookingAddress;
    
    }
    
    
    
    public int getbookingSeats(){
        return this.bookingSeats;
    
    }
    
    public void setbookingSeats(int bookingSeats){
        this.bookingSeats = bookingSeats;
    
    
    
    }
    
    public String getbookingName(){
        return this.bookingName;
    
    }
    
    
    public String getbookingEmailAddress(){
        return this.bookingEmailAddress;
    }
    
    public String getbookingday(){
        return this.bookingday;
    
    
    }
    
    public void setbookingName( String bookingName){
        this.bookingName = bookingName;
    
    }
    
    public void setbookingEmailAddress(String bookingEmailAddress){
        this.bookingEmailAddress = bookingEmailAddress;
    
    }
    
    public void setbookingday(){
        this.bookingday = bookingday;
    
    }
    
    
    
    
    
    public void setbookingAddress(){
        this.bookingAddress = bookingAddress;
    
    }
    
    public String toString(){
        return "/n Bookings: " + this.bookingName;
    
    
    }
    
    
    }
