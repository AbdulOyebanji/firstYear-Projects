package application;

import java.util.Scanner;
/**
 * Write a description of class Flights here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Flights
{
    // instance variables - replace the example below with your own
    private String flightName;
    private String flightDay;
    private String flightDestination;
    private int flightSeats;

    /**
     * Constructor for objects of class Flights
     */
    public Flights()
    {
        // initialise instance variables
        this.flightName = " ";
        this.flightDay = " ";
        this.flightDestination = " ";
        this.flightSeats = 10;
    
    }
    
    public Flights(String name, String day, String destination,int passenger){
        this.flightName = name;
        this.flightDay = day;
        this.flightDestination = destination;
        this.flightSeats = passenger;
        
        
    
    
    }
    
    public String getflightName(){
        return this.flightName;
    
    
    }
    
    public String getflightDay(){
        return this.flightDay;
    
    
    }
    
    public String getflightDestination(){
        return this.flightDestination;
    }
    
    public int getflightSeats(){
        return this.flightSeats;
    }
    
   
    
    public void setflightName( String name){
        this.flightName = name;
    
    
    }
    
    public void setflightDay(String day){
        this.flightDay = day;
    
    }
    
    public void setflightDestination(String destination){
        this.flightDestination = destination;
    
    }
    
    public void setflightSeats(int passenger){
        this.flightSeats = passenger;
    } 
    
    
    
    public String toString(){
        return "/n Flights: " + this.flightName; 
    
    }
    
    
    
    
    

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    
}
