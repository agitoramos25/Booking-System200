/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.bookingsystem112;
import java.util.Scanner;
import java.io.*;
/**
 *
 * @author Agito
 */
public class BookingSystem200 {

   
    public static void main(String[] args) {
        
        //Creating an object from the scanner class to get input from the user.
        Scanner scanner = new Scanner(System.in);
        
        //Creating the welcome message ( for the user interface)
        System.out.println("==========================================");
        System.out.println("Welcome to Booking System");
        System.out.println("==========================================");
        System.out.println("1. Make a Booking.");
        System.out.println("2. View the Booking (admin only)");
        System.out.println("3. Exit");
        System.out.println("===========================================");
        
        //Ask the user to chose one of the options
        System.out.println("Please select an option: ");
        
        
        String option = scanner.nextLine();
        
        switch (option){
            case "1":
                  //Calling the make booking method 
                  makeBooking();
                    break;
            case "2":
                  viewBooking();
            case "3":
                  System.out.println("Exit the progmram");
                  System.exit(0);
                  break;
            default:
                   System.out.println("Please select the correct option");
                   
        }
        
    }
    public static void makeBooking(){
         //Creating an object from the scanner class to get input from the user.
        Scanner scanner = new Scanner(System.in);
        
        //Creating the welcome message ( for the user interface)
        System.out.println("===========================================");
        System.out.println("Please Select the property you would like to stay ");
        System.out.println("===========================================");
        System.out.println("1. Travelodge.");
        System.out.println("2. Marriot Hotel.");
        System.out.println("3. The Pearl Hotel.");
        System.out.println("4. Crown Hotel .");
        System.out.println("5. Premier Inn. ");
        System.out.println("============================================");
        
        //Ask the user to chose one of the options
        System.out.println("Please select an option: ");
        
        
    int accomodationChoice = scanner.nextInt();
    
    //Get the number of days the customer want to stay 
    System.out.println("Please enter the number of days you want to stay: ");
    int days = scanner.nextInt();
    
    //Get futher information from users.
    System.out.println("Please enter your name: ");
    String name = scanner.next();
    
     double total = 0;
     
    switch (accomodationChoice){
            case 1 -> total = CalculateTotalTravelodge(days);
            case 2 -> total = CalculateTotalMarriot(days); //TODO
            case 3 -> total = CalculateTotalThePearlHotel(days); //TODO
            case 4 -> total = CalculateTotalCrownHotel(days); //TODO
            case 5 -> total = CalculateTotalPremierInn(days); //TODO
            
            default -> System.out.println("Please select the correct option"); 
}
   String content = name + "," + total;
            
            saveBooking(content);
            System.out.println("The total cost is : $" + total);
}
public static void saveBooking(String contetnt) { 
    
try (BufferedWriter writer = new BufferedWriter(new FileWriter("Booking.csv",true))){
    writer.write(contetnt);
    writer.newLine();
    
} catch (IOException e ){
        System.out.println("Error while from the file "+ e.getMessage());
}
            
}



public static double CalculateTotalTravelodge(int days)
{
   //Setting the daily rate for the accomodation 
    double DAILY_RATE = 260;
    double CARD_FEE = 3;
    double VAT = 0.10;
    double DISCOUNT = 0.10;
    
    //calculate the daily rate 
    double subtotal = DAILY_RATE * days;
    
    //check the discount eligibility
    if(days >= 14){
        subtotal -= subtotal * DISCOUNT;
    }
    
    //add card fees
    double total = subtotal + CARD_FEE;
    
    total += total * VAT;

    return total;

}

public static double CalculateTotalMarriotHotel(int days)
{
   //Setting the daily rate for the accomodation 
    double DAILY_RATE = 220;
    double CARD_FEE = 3;
    double VAT = 0.5;
    double DISCOUNT = 0.5;
    
    //calculate the daily rate 
    double subtotal = DAILY_RATE * days;
    
    //check the discount eligibility
    if(days >= 14){
        subtotal -= subtotal * DISCOUNT;
    }
    
    //add card fees
    double total = subtotal + CARD_FEE;
    
    total += total * VAT;

    return total;

}

public static double CalculateTotalThePearlHotel(int days)
{
   //Setting the daily rate for the accomodation 
    double DAILY_RATE = 200;
    double CARD_FEE = 3;
    double VAT = 0.15;
    double DISCOUNT = 0.5;
    
    //calculate the daily rate 
    double subtotal = DAILY_RATE * days;
    
    //check the discount eligibility
    if(days >= 14){
        subtotal -= subtotal * DISCOUNT;
    }
    
    //add card fees
    double total = subtotal + CARD_FEE;
    
    total += total * VAT;

    return total;

}
public static double CalculateTotalCrownHotel(int days)
{
   //Setting the daily rate for the accomodation 
    double DAILY_RATE = 155;
    double CARD_FEE = 2;
    double VAT = 0.15;
    double DISCOUNT = 0.5;
    
    //calculate the daily rate 
    double subtotal = DAILY_RATE * days;
    
    //check the discount eligibility
    if(days >= 14){
        subtotal -= subtotal * DISCOUNT;
    }
    
    //add card fees
    double total = subtotal + CARD_FEE;
    
    total += total * VAT;

    return total;

}
public static double CalculateTotalPremierInn(int days)
{
   //Setting the daily rate for the accomodation 
    double DAILY_RATE = 144;
    double CARD_FEE = 2;
    double VAT = 0.10;
    double DISCOUNT = 0.10;
    
    //calculate the daily rate 
    double subtotal = DAILY_RATE * days;
    
    //check the discount eligibility
    if(days >= 14){
        subtotal -= subtotal * DISCOUNT;
    }
    
    //add card fees
    double total = subtotal + CARD_FEE;
    
    total += total * VAT;

    return total;


}

    
    public static void viewBooking(){
        try (BufferedReader reader = new BufferedReader(new FileReader("Booking.csv"))){
             
            String line;
            while((line = reader.readLine()) != null){
                System.out.println(line);             
            }
    
         } catch (IOException e ){
           System.out.println("Error while from the file "+ e.getMessage());   
        }
    }

    private static double CalculateTotalMarriot(int days) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    

}

    
    


    
    


    
    

