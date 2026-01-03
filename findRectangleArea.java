import java.util.Scanner;

/**
 * The findRectangleArea class serves as the main driver program for calculating
 * the volume of different geometric shapes using object-oriented principles.
 *
 * The program prompts the user to select a shape (Cylinder, Cube, or Sphere),
 * gathers the required dimensions from the user, and then calls the appropriate
 * calculation class to compute and display the volume.
 */

public class findRectangleArea {

    public static void main(String[] args) {

        // Scanner object used to read user input from the command line
        Scanner scanner = new Scanner(System.in);

        int numberSelection;

        // Ensures the user selects a valid menu option
        do {
            System.out.print(
                    "Please select select a shape by typing the corresponding number - 1: Cylinder, 2: Cube, 3: Shpere, 4: Rectangle: ");

            numberSelection = scanner.nextInt();

            // Input validation for menu selection
            if (numberSelection < 1 || numberSelection > 4) {
                System.out.print(
                        "INVALID CHOICE... please select one of the following - 1: Cylinder, 2: Cube', 3: Shpere, 4: Rectangle: ");

            }
        } while (numberSelection < 1 || numberSelection > 4);

        // Switch statment determines which shape the calculation will be performed
        switch (numberSelection) {
            case 1:
                // Cylinder volume calculation
                System.out.print("Please enter the height: ");

                int cylinderHeight = scanner.nextInt();

                System.out.print("Please enter the radius: ");

                int cylinderRadius = scanner.nextInt();

                double cylinderVolume = cylinderCalculation.calculate(cylinderHeight, cylinderRadius);

                System.out.println("Your cylinder's volume is: " + cylinderVolume);
                break;
            case 2:
                // Cube volume calculation
                System.out.print("Please enter cube edge: ");

                double cubeEdge = scanner.nextInt();

                double cubeVolume = cubeCalculation.calculate(cubeEdge);

                System.out.println("Your cubes volume is: " + cubeVolume);

                break;

            case 3:
                // Sphere volume calculation
                System.out.print("Please enter sphere radius: ");

                double sphereRadius = scanner.nextDouble();

                double sphereVolume = sphereCalculation.calculate(sphereRadius);

                System.out.println("Your sphere's volume is: " + sphereVolume);

                break;

            case 4:
                // Rectangle area calculation
                System.out.print("Please enter height: ");

                int rectangleHeight = scanner.nextInt();

                System.out.print("Please enter width: ");

                int rectangleWidth = scanner.nextInt();

                int rectangleArea = rectangleCalculation.calculate(rectangleWidth, rectangleHeight);

                System.out.println("Your rectangle's area is: " + rectangleArea);

            default:

                break;
        }
        scanner.close();

    }

}