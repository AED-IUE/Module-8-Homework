 /* This program displays the solution to the following exercise:
       
   
    Exercise 04.01 ( Geometry: area of a pentagon )
    "Write a program that prompts the user to enter the length
      from the center of a pentagon to a vertex and computes the area of the pentagon, as shown in
      the following figure.
    
      The formula for computing the area of a pentagon is Area = (5 * s^2)/ (4 *tan(π/5)), where 
      s is the length of a side. The side can be computed using the formula s = 2r sin(π/5), where
      r is the length from the center of a pentagon to a vertex. Round two digits after the
      decimal point.
    "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Exercise04_01 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    // Promt for r, the length from the center of a pentagon to a vertex
    System.out.print("Enter the length from the center of a pentagon to a vertex: ");
    double r = input.nextDouble();

    // Compute the side s with the formula s = 2r sin(π/5)
    double s = 2 * r * Math.sin(Math.PI / 5);

    // Compute the area with the formula Area = (5 * s^2)/ (4 *tan(π/5))
    double area = (5 * s * s) / (4 * Math.tan(Math.PI / 5));

    // Display the result rounded to two decimal points
    System.out.printf("The area of the pentagon is %.2f\n", area);

       

     //Close scanner (necessary?)
     input.close();       
    
    }
}     