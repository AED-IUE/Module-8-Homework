 /* This program displays the solution to the following exercise:
       
   
    Listing 4.2 ( OrderTwoCities.java )
    "4.2 gives a program that prompts the user to enter two cities and displays 
        them in alphabetical order.


    "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Listing04_02 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    // Prompt the user to enter two cities
    System.out.print("Enter the first city: ");
    String city1 = input.nextLine();
    System.out.print("Enter the second city: ");
    String city2 = input.nextLine();

    if (city1.compareTo(city2) < 0)
      System.out.println("The cities in alphabetical order are " +
        city1 + " and " + city2);
    else
      System.out.println("The cities in alphabetical order are " +
        city2 + " and " + city1);


    
     //

    
     //Close scanner (Not in textbook but good practice) - AED
     input.close();       



    }
}     