/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.librarymanagementsystem;
import java.util.Scanner;


/**
 *
 * @author HP
 */
public class LibraryManagementSystem {

    public static void main(String[] args) {
        Scanner p = new Scanner(System.in); 
        char again ;
        System.out.println("=======================================");
        System.out.println("Welcome to the Integrated Library!");
        System.out.println("=========================================");
        System.out.println("How can I help you?");
         System.out.println("If you want to borrow books, please follow the steps");
         System.out.println("We have alot of books ");
         System.out.println("1 =Romance , 2 =Drama / Tragedy , 3 =Mystery & Crime,");
         System.out.println("4 =Thriller & Suspense ,5 =Science Fiction / Sci-Fi ,6 = Fantasy");
         System.out.println("7 =Adventure & Action ,8 =Comedy / Satire ,9 =Historical Fiction");
         System.out.println("Here are all the books available in the library. Which book would you like");
          boolean hasDetails = false;
boolean book1Taken = false;
boolean book2Taken = false;
boolean book3Taken = false;
boolean book4Taken = false;
boolean book5Taken = false;
boolean book6Taken = false;
boolean book7Taken = false;
boolean book8Taken = false;
boolean book9Taken = false;
         int boooks = p.nextInt();  
    do{
                 switch (boooks) {
            case 1:
                System.out.println("Book Number: 101");
                System.out.println("Title: Pride and Prejudice");
                System.out.println("Author: Jane Austen");
                if(book1Taken==false){
                     System.out.println("it a vailable");
        System.out.println("you can to take it ");
         }else{
        System.out.println("Sorry, this book is already borrowed");
                }
                        
                break;
            case 2:
                System.out.println("Book Number: 102");
                System.out.println("Title: Les Miserables");
                System.out.println("Author: Victor Hugo");
                 if(book2Taken==false){
                     System.out.println("it a vailable");
        System.out.println("you can to take it ");
         }else
        System.out.println("Sorry, this book is already borrowed");
                break;
            case 3:
                System.out.println("Book Number: 103");
                System.out.println("Title: Murder on the Orient Express");
                System.out.println("Author: Agatha Christie");
                 if(book3Taken==false){
                     System.out.println("it a vailable");
        System.out.println("you can to take it ");
         }else
        System.out.println("Sorry, this book is already borrowed");
                break;
            case 4:
                System.out.println("Book Number: 104");
                System.out.println("Title: The Silent Patient");
                System.out.println("Author: Alex Michaelides");
                 if(book4Taken==false){
                     System.out.println("it a vailable");
        System.out.println("you can to take it ");
         }else
        System.out.println("Sorry, this book is already borrowed");
                break;
            case 5:
                System.out.println("Book Number: 105");
                System.out.println("Title: Dune");
                System.out.println("Author: Frank Herbert");
                 if(book5Taken==false){
                     System.out.println("it a vailable");
        System.out.println("you can to take it ");
         }else
        System.out.println("Sorry, this book is already borrowed");
                break;
            case 6:
                System.out.println("Book Number: 106");
                System.out.println("Title: Harry Potter");
                System.out.println("Author: J.K. Rowling");
                 if(book6Taken==false){
                     System.out.println("it a vailable");
        System.out.println("you can to take it ");
         }else
        System.out.println("Sorry, this book is already borrowed");
                break;
            case 7:
                System.out.println("Book Number: 107");
                System.out.println("Title: The Alchemist");
                System.out.println("Author: Paulo Coelho");
                 if(book7Taken==false){
                     System.out.println("it a vailable");
        System.out.println("you can to take it ");
         }else
        System.out.println("Sorry, this book is already borrowed");
                break;
            case 8:
                System.out.println("Book Number: 108");
                System.out.println("Title: Three Men in a Boat");
                System.out.println("Author: Jerome K. Jerome");
                 if(book8Taken==false){
                     System.out.println("it a vailable");
        System.out.println("you can to take it ");
         }else
        System.out.println("Sorry, this book is already borrowed");
                break;
            case 9:
                System.out.println("Book Number: 109");
                System.out.println("Title: The Book Thief");
                System.out.println("Author: Markus Zusak");
                 if(book9Taken==false){
                     System.out.println("it a vailable");
        System.out.println("you can to take it ");
         }else
        System.out.println("Sorry, this book is already borrowed");
                break;
                    default:
                           System.out.println("Invalid choice! Please choose from 1 to 9."); 
          }
               
                 System.out.println("You must enter some details about yourself: your phone number, your name, and your address.");
                System.out.println("Have you borrowed a book before? Enter true (no need to re-enter your details) or false (first time):");
                 p.nextLine();
                 if(hasDetails)
                 p.nextLine();
                  System.out.println("Enter your phone number:");
               String phone = p.nextLine();

                    while (!phone.startsWith("+970") && !phone.startsWith("+972")) {
             System.out.println("Your number is wrong, you must add the country code (+970). Try again:");
               phone = p.nextLine();
              }
                      System.out.println("Your number is correct.");

                    
               
                  System.out.println("inter your name ");
                 String name = p.nextLine(); 
                 System.out.println(" inter your address");
                 String address = p.nextLine(); 
                 if (!phone.isEmpty() && !name.isEmpty() && !address.isEmpty()) {
                      System.out.println("Your details have been saved successfully!");
                      hasDetails = true;
                   } else {
                       System.out.println("Error: Please enter all details.");
                 }
                 System.out.println("Do you want another book? (y/n):");
                     again = p.next().charAt(0);
                 }while (again == 'y' || again == 'Y');
               System.out.println("\n--- Additional Library Services ---");
                     System.out.println("If you want to return the book, press 1.");
                System.out.println("If you have any problem in the library, press 2.");
                System.out.println("If you want the library's email, press 3.");
            int number = p.nextInt();
           p.nextLine(); 
             if (number == 1) {
               System.out.println("What is the title of the book?");
            String title = p.nextLine();
        System.out.println("Return the book to the library: " + title);
            System.out.println("Thank you for returning the book.");
}         else if (number == 2) {
           System.out.println("Call this number to follow up on solving your problem: +97059XXXXXXX");
}     else if (number == 3) {
       System.out.println("Library Email: library@example.com");
}    else {
         System.out.println("Invalid choice!");
}





       System.out.println("==================================================================");
       System.out.println("Thank you for visiting the Integrated Library.");
        System.out.println("Keep reading, keep growing, and we look forward to seeing you again!");
         System.out.println("==================================================================");



    
        
    }
     
           
             
        }


    
              



