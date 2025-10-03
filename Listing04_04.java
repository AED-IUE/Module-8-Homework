 /* This program displays the solution to the following exercise:
       
   
    Listing 4.4 ( HexDigit2Dec.java )
    "    The hexadecimal number system has 16 digits: 0–9, A–F. The letters A, B, C, D, E, and F
correspond to the decimal numbers 10, 11, 12, 13, 14, and 15. We now write a program that
prompts the user to enter a hex digit and display its corresponding decimal value, as given in
CodeAnimation 4.4.


    "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Listing04_04 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    System.out.print("Enter a hex digit: ");
    String hexString = input.nextLine();

    //Check if the input is a single character
    if (hexString.length() != 1) {
      System.out.println("You must enter exactly one character");
      System.exit(1);
    }

    //Display decimal value for hex digit
    char ch = Character.toUpperCase(hexString.charAt(0));
    if ('A' <= ch && ch <= 'F') {
      int value = ch - 'A' + 10;
      System.out.println("The decimal value for hex digit " + ch + " is " + value);
    }

    else if (Character.isDigit(ch)) {
      System.out.println("The decimal value for hex digit " + ch + " is " + ch);
    }

    else {
      System.out.println(ch + " is an invalid input");
    }
    

    //Close scanner (Not in textbook but good practice) - AED
     input.close();       
    
    }
}     