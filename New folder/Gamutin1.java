/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gamutin1;

/**
 *
 * @author GAMUTIN_CPE113
 */
public class Gamutin1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        EngineeringPoint point1 = new EngineeringPoint (3,4);
        EngineeringPoint point2 = new EngineeringPoint (9,12);
        EngineeringPoint point3 = new EngineeringPoint (3,10);
        
        System.out.println("===== ENGINEERING DISTANCE AND SLOPE ANALYZER =====");
        
        System.out.println("---Point 1 to 2---");
        System.out.printf("Point 1 (%.2f, %.2f)%n" , point1.getX(), point1.getY());
        System.out.printf("Point 2 (%.2f, %.2f)%n" , point2.getX(), point2.getY());
        System.out.printf("Distance:  %.2f units%n" , point1.calculateDistance(point2));
        System.out.printf("Slope:  %.2f%n" , point1.calculateSlope(point2));
        
        System.out.println("\n---Point 2 to 3---");
        System.out.printf("Point 2 (%.2f, %.2f)%n", point2.getX(), point2.getY());
        System.out.printf("Point 3 (%.2f, %.2f)%n", point3.getX(), point3.getY());
        System.out.printf("Distance: %.2f units%n", point2.calculateDistance(point3));
        
        if (point2.getX() == point3.getX()) {
            System.out.println("Slope: Undefined (Vertical Line)");
        } else {
            System.out.printf("Slope: %.2f%n", point2.calculateSlope(point3));
        }
        
        System.out.println("\n---Point 1 to 3---");
        System.out.printf("Point 1 (%.2f, %.2f)%n", point1.getX(), point1.getY());
        System.out.printf("Point 3 (%.2f, %.2f)%n", point3.getX(), point3.getY());
        System.out.printf("Distance: %.2f units%n", point1.calculateDistance(point3));
        
        if (point1.getX() == point3.getX()) {
            System.out.println("Slope: Undefined (Vertical Line)");
        } else {
            System.out.printf("Slope: %.2f%n", point1.calculateSlope(point3));
        }
        
    }
    
}
