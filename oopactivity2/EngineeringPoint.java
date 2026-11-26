/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopactivity2;

/**
 *
 * @author DASMARIÑAS_CPE113
 */
public class EngineeringPoint {
    private double x;
    private double y;
    
    public EngineeringPoint(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    void setX(double x) {
        this.x = x;
    }
    
    void setY(double y) {
        this.y = y;
    }

    double getX() {
        return this.x;
    }
    
    double getY() {
        return this.y;
    }
    
    double calculateDistance(EngineeringPoint point) {
        return Math.sqrt(Math.pow((point.x - this.x), 2) + Math.pow((point.y - this.y), 2));
    }
    
    double calculateSlope(EngineeringPoint point) {
        if (this.x == point.x) {
            return Double.NaN;
        }
        return (point.y - this.y) / (point.x - this.x);
    }
}
