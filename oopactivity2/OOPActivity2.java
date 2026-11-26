/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oopactivity2;

import java.util.Scanner;

/**
 *
 * @author DASMARIÑAS_CPE113
 */
public class OOPActivity2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        
        System.out.println("===== ENGINEERING DISTANCE AND SLOPE ANALYZER =====");
        System.out.println();
        System.out.print("Enter point A's x-coordinate: ");
        double x1 = input.nextDouble();
        System.out.print("Enter point A's y-coordinate: ");
        double y1 = input.nextDouble();
        System.out.print("Enter point B's x-coordinate: ");
        double x2 = input.nextDouble();
        System.out.print("Enter point B's y-coordinate: ");
        double y2 = input.nextDouble();
        System.out.print("Enter point C's x-coordinate: ");
        double x3 = input.nextDouble();
        System.out.print("Enter point C's y-coordinate: ");
        double y3 = input.nextDouble();
        System.out.println();
        
        EngineeringPoint pointA = new EngineeringPoint(x1, y1);
        EngineeringPoint pointB = new EngineeringPoint(x2, y2);
        EngineeringPoint pointC = new EngineeringPoint(x3, y3);
        
        
        System.out.println("Point A: (" + pointA.getX() + ", " + pointA.getY() + ")");
        System.out.println("Point B: (" + pointB.getX() + ", " + pointB.getY() + ")");
        System.out.println("Point C: (" + pointC.getX() + ", " + pointC.getY() + ")");
        System.out.println();
        
        System.out.println("Distance between point A and point B: " + pointA.calculateDistance(pointB));
        double slope1 = pointA.calculateSlope(pointB);
        if (Double.isNaN(slope1)) {
            System.out.println("Slope of the line AB: Undefined");
        } else {
            System.out.println("Slope of the line AB: " + slope1);
        }
        
        System.out.println("Distance between point B and point C: " + pointB.calculateDistance(pointC));
        double slope2 = pointB.calculateSlope(pointC);
        if (Double.isNaN(slope2)) {
            System.out.println("Slope of the line BC: Undefined");
        } else {
            System.out.println("Slope of the line BC: " + slope2);
        }
        
        System.out.println("Distance between point C and point A: " + pointC.calculateDistance(pointA));
        double slope3 = pointC.calculateSlope(pointA);
        if (Double.isNaN(slope3)) {
            System.out.println("Slope of the line CA: Undefined");
        } else {
            System.out.println("Slope of the line CA: " + slope3);
        }
    }
}
