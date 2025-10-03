 /* This program displays the solution to the following exercise:
       
   
    Exercise 04.03 ( Geography: estimate areas )
    "4.3 (Geography: estimate areas) Use the GPS locations for Atlanta, Georgia; Orlando, Florida;
      Savannah, Georgia; and Charlotte, North Carolina in the figure in Section 4.1 to compute the
      estimated area enclosed by these four cities. (Hint: Use the formula in Programming Exercise
      4.2 to compute the distance between two cities. Divide the polygon into two triangles and use
      the formula in Programming Exercise 2.19 to compute the area of a triangle.)
      
    "


    Page 268 has an image of the four cities with their GPS coordinates. The coordinates are:
    Atlanta, Georgia (33.7489954, -84.3879824)
    Charlotte, North Carolina (35.2270869, -80.8431267)
    Savannah, Georgia (32.0835407, -81.0998342)
    Orlando, Florida (28.5383355, -81.3792365)

    I'll make my two triangles by drawing a vertical line from Charlotte to Orlando, so my triangles
    will be Orlando-Atlanta-Charlotte (OAC) and Charlotte-Savannah-Orlando (CSO).

    For reference, Problem 4.2 is as follows:
   " 4.2 (Geometry: great circle distance) The great circle distance is the distance between two
      points on the surface of a sphere. Let (x1, y1) and (x2, y2) be the geographical latitude and
      longitude of two points. The great circle distance between the two points can be computed
      using the following formula:

        d = radius * arccos(sin(x_1) * sin(x_2) + cos(x_1) * cos(x_2) * cos(y_1 - y_2))

    Write a program that prompts the user to enter the latitude and longitude of two points on
      the earth in degrees and displays its great circle distance. The average radius of the earth is
      6,371.01 km. Note you need to convert the degrees into radians using the Math.toRadians
      method since the Java trigonometric methods use radians. The latitude and longitude degrees
      in the formula are for north and west. Use negative to indicate south and east degrees.

        "


    Page 179 has problem 2.19, which is the formula for the area of a triangle given its three sides:
    s = (side1 + side2 + side3) / 2
    area = sqrt(s * (s - side1) * (s - side2) * (s - side3))

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Exercise04_03 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    // Coordinates of the four cities
    double latitudeAtlanta = 33.7489954;
    double longitudeAtlanta = -84.3879824;
    
    double latitudeCharlotte = 35.2270869;
    double longitudeCharlotte = -80.8431267;
    
    double latitudeSavannah = 32.0835407;
    double longitudeSavannah = -81.0998342;
    
    double latitudeOrlando = 28.5383355;
    double longitudeOrlando = -81.3792365;

    // Radius of the earth
    double radius = 6371.01; // in kilometers as per the textbook

    // Compute the three sides of triangle OAC
    double sideOA = radius * Math.acos(Math.sin(Math.toRadians(latitudeOrlando)) * Math.sin(Math.toRadians(latitudeAtlanta)) +
          Math.cos(Math.toRadians(latitudeOrlando)) * Math.cos(Math.toRadians(latitudeAtlanta)) *
          Math.cos(Math.toRadians(longitudeOrlando - longitudeAtlanta)));

    double sideAC = radius * Math.acos(Math.sin(Math.toRadians(latitudeAtlanta)) * Math.sin(Math.toRadians(latitudeCharlotte)) +
          Math.cos(Math.toRadians(latitudeAtlanta)) * Math.cos(Math.toRadians(latitudeCharlotte)) *
          Math.cos(Math.toRadians(longitudeAtlanta - longitudeCharlotte)));

    double sideOC = radius * Math.acos(Math.sin(Math.toRadians(latitudeOrlando)) * Math.sin(Math.toRadians(latitudeCharlotte)) +
          Math.cos(Math.toRadians(latitudeOrlando)) * Math.cos(Math.toRadians(latitudeCharlotte)) *
          Math.cos(Math.toRadians(longitudeOrlando - longitudeCharlotte)));

    // Compute the area of triangle OAC
    double sOAC = (sideOA + sideAC + sideOC) / 2;
    double areaOAC = Math.sqrt(sOAC * (sOAC - sideOA) * (sOAC - sideAC) * (sOAC - sideOC));



    // Compute the three sides of triangle CSO
    double sideCS = radius * Math.acos(Math.sin(Math.toRadians(latitudeCharlotte)) * Math.sin(Math.toRadians(latitudeSavannah)) +
         Math.cos(Math.toRadians(latitudeCharlotte)) * Math.cos(Math.toRadians(latitudeSavannah)) *
         Math.cos(Math.toRadians(longitudeCharlotte - longitudeSavannah)));

    double sideCO = radius * Math.acos(Math.sin(Math.toRadians(latitudeCharlotte)) * Math.sin(Math.toRadians(latitudeOrlando)) +
         Math.cos(Math.toRadians(latitudeCharlotte)) * Math.cos(Math.toRadians(latitudeOrlando)) *
         Math.cos(Math.toRadians(longitudeCharlotte - longitudeOrlando)));

    double sideSO = radius * Math.acos(Math.sin(Math.toRadians(latitudeSavannah)) * Math.sin(Math.toRadians(latitudeOrlando)) +
         Math.cos(Math.toRadians(latitudeSavannah)) * Math.cos(Math.toRadians(latitudeOrlando)) *
         Math.cos(Math.toRadians(longitudeSavannah - longitudeOrlando)));

    // Compute the area of triangle CSO
    double sCSO = (sideCS + sideCO + sideSO) / 2;
    double areaCSO = Math.sqrt(sCSO * (sCSO - sideCS) * (sCSO - sideCO) * (sCSO - sideSO));



    // Compute the total area
    double totalArea = areaOAC + areaCSO;

    // Display the result
    System.out.printf("The estimated area enclosed by the four cities is about %.4f kilometers squared.%n", totalArea);



     //Close scanner (necessary?)
     input.close();       
    
    }
}     