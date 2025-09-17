package application;

import java.util.Scanner;
import java.util.ArrayList;
/**
 * Write a description of class Driver here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Driver 
{
    // instance variables - replace the example below with your own
    Driver flightdetails;
    ArrayList<Flights> FlightList;
    ArrayList<Bookings> BookingList;

    /**
     * Constructor for objects of class Start
     */
    public Driver()

    {
        // initialise instance variables

        Scanner scan = new Scanner(System.in);
        FlightList = new ArrayList<Flights>();
        BookingList = new ArrayList<Bookings>();
        int seats;
        String destination;
        String day;
        String bookingEmailAddress;
        int option;
        Flights();

        do{ 
            option = menu();
            if(option ==1){
                Booking();

            }

            else if(option ==2){
                CancelBooking();

            }
            else if(option ==3){
                flightSchedulue();

            }
            else if(option ==4){
                displayBookings();

            }
            else if(option ==5){
                depatureTime();

            }
            else if(option ==6){
                passengerAction();

            }

        }while(option !=7);

    }

    public int menu(){
        Scanner scan = new Scanner(System.in);
        int menu = 0;

        System.out.println("1. Make a Booking");
        System.out.println("2. Cancel Booking ");
        System.out.println("3. Display full flight Schedulue");
        System.out.println("4. Display passener with Bookings");
        System.out.println("5. Departure Time");
        System.out.println("6. Passenger Action ");
        System.out.println("7. Exist System");

        System.out.println("Enter menu option:");
        menu = scan.nextInt();

        do{
            if(menu>7 ||menu <=0){
                System.out.println("Enter a valid menu option between 1-7:");
                menu= scan.nextInt();
                scan.nextLine();

            }

        }while(menu >7  || menu<=0  );
        return menu;

    }

    public void Flights(){
        Scanner scan = new Scanner(System.in);
        String name;
        int seats =10;
        String destination;
        String day;

        Flights flight1;

        for (int i = 0; i <5; i++){
            System.out.println(" Enter the flight name");
            name = scan.nextLine();

            while(name.length()!=5 ){

                System.out.println("Flight name should start with EI and have 5 characters");
                System.out.println("Enter  Flight name again ");
                name = scan.nextLine();

            }

            while(!(name.charAt(0) == 'E'  && (name.charAt(1))== 'I'))
            {
                System.out.println("Flight name should start with EI and have 5 characters");
                System.out.println("Enter  Flight name again ");
                name = scan.nextLine();

            }
            System.out.println("Enter the day");
            day = scan.nextLine();
            while(!day.equalsIgnoreCase( "Monday")&& !day.equalsIgnoreCase ("Tuesday")&& !day.equalsIgnoreCase (" Wednesday" )&&!day.equalsIgnoreCase( "Thursday")&& !day.equalsIgnoreCase ("Friday") && !day.equalsIgnoreCase( "Saturday") && !day.equalsIgnoreCase("Sunday")){
                System.out.println("Enter the  correct day of the week");
                day = scan.nextLine();

            }
            System.out.println("enter a destination");
            destination = scan.nextLine();

            flight1 = new Flights(name,destination,day,seats);
            FlightList.add(flight1);

        }
    }

    public void Booking(){
        Scanner scan = new Scanner(System.in);
        String day;
        String destination;
        int seats;
        String bookingEmailAddress;
        String bookingAddress;
        int newSeats;
        String name;
        boolean realFlight = false;
        boolean isPassengerBooked = false;
        Bookings booking ;

        System.out.println("enter the  desired destination ");
        destination = scan.nextLine();

        System.out.println("Enter the booking day");
        day = scan.nextLine();

        for( Flights f: FlightList){
            if(f.getflightDestination().equalsIgnoreCase(destination) && f.getflightDay().equalsIgnoreCase(day)){

                System.out.println("Enter the passenger email");
                bookingEmailAddress = scan.nextLine();
                realFlight = true;
            }
        }

        if(realFlight =true){
            System.out.println("Enter the passenger email");
            bookingEmailAddress = scan.nextLine();

            for(Bookings b: BookingList){
                if(b.getbookingEmailAddress().equalsIgnoreCase(bookingEmailAddress)){
                   isPassengerBooked = true;
                    System.out.println(bookingEmailAddress + " " + " is already a passenger    "); 
                    break;
                }
            }

            System.out.println("enter passenger name");
            name = scan.nextLine();

            System.out.println("Enter the address");
            bookingAddress = scan.nextLine();

            System.out.println("Enter the amount of seats");
            seats = scan.nextInt();
            while(seats>10){
                System.out.println("please enter a valid amount of seats");
                System.out.println("Enter the amount of seats");
                seats = scan.nextInt();

            }

            booking = new Bookings( seats,name,bookingAddress,bookingEmailAddress);
            BookingList.add(booking); 
            System.out.println( "Destination:"+ destination +  "  "  + "Day:"+ day + " " + "seats:"+ seats +" "+ "Address:" + " "+bookingAddress+ " " +"EmailAddress:"+ bookingEmailAddress);

            newSeats = 10 - seats;
            System.out.println("New Available seats is:" + newSeats);


        }
        
    }

    public void CancelBooking(){
        Scanner scan = new Scanner(System.in);
        String Email;

        System.out.println("Enter the passnger Email");
        Email = scan.nextLine();

        for(Bookings b: BookingList){
            if(b.getbookingEmailAddress().equalsIgnoreCase(Email)){

            }
        }
    }

    public void flightSchedulue(){
        System.out.println("Flight Schedule");
        Scanner scan = new Scanner(System.in);
        System.out.println("/f");
        System.out.print("Flights:");

        for(Flights f: FlightList){
            System.out.println(f.toString());

        }

    }

    public void displayBookings(){
        Scanner scan = new Scanner(System.in);
        System.out.println("/f");
        System.out.print("Bookings");

        for(Bookings b: BookingList){
            System.out.println(b.toString());

        }

    }

    public void depatureTime(){
        Scanner scan = new Scanner(System.in);
        String passengerEmail;
        Boolean foundBooking = false;
        String flightName;
        String departureTime;
        System.out.println("Enter the passenger Email");
        passengerEmail = scan.nextLine();
        foundBooking = true;
        System.out.println("Enter the departure of the flight");
        departureTime = scan.nextLine();
        System.out.println("Flight Notification");
        System.out.println("Departure Time:" + departureTime);

    }

    public void passengerAction(){
        Scanner scan = new Scanner(System.in);
        String bookingEmailAddress;
        System.out.println("Enter the passenger email");
        bookingEmailAddress = scan.nextLine();

        String answer;

        System.out.println("Would like food on the flight yes or no");
        answer = scan.nextLine();
        

        if(answer.equalsIgnoreCase("Yes")){
            System.out.println( bookingEmailAddress + " " +" will receive a meal on their flight");

        }

        if(answer.equalsIgnoreCase("No")){
            System.out.println( bookingEmailAddress + " " +" will not receive a meal on their flight");

        }

    }

    public static void main(String[] args)
    {
        new Driver();

    }
}
//}

