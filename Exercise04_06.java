 /* This program displays the solution to the following exercise:
       
   
    Exercise 04.06 ( Corner point coordinates )
    "Write a program that generates three random points on a circle centered at (0, 0) with radius 40
        and displays three angles in a triangle formed by these three points, as shown in Figure
        4.4a. Display angles in degrees. (Hint: Generate a random angle α in radians between 0
        and 2π, as shown in Figure 4.4b and the point determined by this angle is
        (r*cos(α), r*sin(α)) .)
    
    "

    Notes:
    The radius is fixed at 40
    All points are generated randomly and should lie on the circle, but I need to verify that
      no points are the same so that a triangle is actually formed. If two points are the same,
      I'll generate one of them and check again a second time to be sure. If they are still the same,
      my program will just continue and the output will show "0.00 NaN NaN" for the angles.

    Page 202 of textbook covered the idea of using epsilon to compare two decimals and using 
      " final double EPSILON = 1E-14; " to define the precision of the comparison.

    I used some of the code from Listing04_01.java to compute the angles of the triangle
      once I had the coordinates of the three points and redid the output formatting to use printf
      to use format specifiers that I learned about and for using fewer lines of code.

     --Written by Adrian Daniel with some autofill on VS Code--
   */


   public class Exercise04_06 {
  
    public static void main(String[] args) {
   
      // Generate three random angles in radians between 0 and 2π
      double angle1 = Math.random() * 2 * Math.PI;
      double angle2 = Math.random() * 2 * Math.PI; 
      double angle3 = Math.random() * 2 * Math.PI;

      // Find the coordinates of the three points on the circle with radius, r, of 40
      double r = 40;
      double point1_x = r * Math.cos(angle1);
      double point1_y = r * Math.sin(angle1);
    
      double point2_x = r * Math.cos(angle2);
      double point2_y = r * Math.sin(angle2);
    
      double point3_x = r * Math.cos(angle3);
      double point3_y = r * Math.sin(angle3);

      final double EPSILON = 1E-14; // From page 202 of textbook - used to compare two decimals for equality
   
    
    
    // Check if any points are the same, if so, regenerate at least one of them
    if (Math.abs(point1_x - point2_x) < EPSILON && Math.abs(point1_y - point2_y) < EPSILON) {
      // Regenerate point2
      angle2 = Math.random() * 2 * Math.PI; 
      point2_x = r * Math.cos(angle2);
      point2_y = r * Math.sin(angle2);
    }

    // Check the same pair again in case the new point2 is still the same as point1
    if (Math.abs(point1_x - point2_x) < EPSILON && Math.abs(point1_y - point2_y) < EPSILON) {
      // Regenerate point2
      angle2 = Math.random() * 2 * Math.PI; 
      point2_x = r * Math.cos(angle2);
      point2_y = r * Math.sin(angle2);
    }



    if (Math.abs(point1_x - point3_x) < EPSILON && Math.abs(point1_y - point3_y) < EPSILON) {
      // Regenerate point3
      angle3 = Math.random() * 2 * Math.PI; 
      point3_x = r * Math.cos(angle3);
      point3_y = r * Math.sin(angle3);
    }

    // Check the same pair again in case the new point3 is still the same as point1
    if (Math.abs(point1_x - point3_x) < EPSILON && Math.abs(point1_y - point3_y) < EPSILON) {
      // Regenerate point3
      angle3 = Math.random() * 2 * Math.PI; 
      point3_x = r * Math.cos(angle3);
      point3_y = r * Math.sin(angle3);
    }




    if (Math.abs(point2_x - point3_x) < EPSILON && Math.abs(point2_y - point3_y) < EPSILON) {
      // Regenerate point3
      angle3 = Math.random() * 2 * Math.PI; 
      point3_x = r * Math.cos(angle3);
      point3_y = r * Math.sin(angle3);
    }

    // Check the same pair again in case the new point3 is still the same as point2
    if (Math.abs(point2_x - point3_x) < EPSILON && Math.abs(point2_y - point3_y) < EPSILON) {
      // Regenerate point3
      angle3 = Math.random() * 2 * Math.PI; 
      point3_x = r * Math.cos(angle3);
      point3_y = r * Math.sin(angle3);
    }


    // Test what happens if two points are the same
    // point1_x=point2_x; 
    // point1_y=point2_y; 


    // Compute three sides
    double a = Math.sqrt((point1_x - point2_x)*(point1_x - point2_x) + (point1_y - point2_y) * (point1_y - point2_y));
    double b = Math.sqrt((point1_x - point3_x)*(point1_x - point3_x) + (point1_y - point3_y) * (point1_y - point3_y));
    double c = Math.sqrt((point2_x - point3_x)*(point2_x - point3_x) + (point2_y - point3_y) * (point2_y - point3_y));

    // Compute three angles
    double A = Math.toDegrees(Math.acos((a * a - b * b - c * c) / (-2 * b * c)));
    double B = Math.toDegrees(Math.acos((b * b - a * a - c * c) / (-2 * a * c)));
    double C = Math.toDegrees(Math.acos((c * c - b * b - a * a) / (-2 * a * b)));

    // Display results
    System.out.printf("The three angles are %.2f %.2f %.2f\n", A, B, C);
   
    

  
    }
}     