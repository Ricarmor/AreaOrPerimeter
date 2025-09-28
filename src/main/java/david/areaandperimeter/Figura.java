/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package david.areaandperimeter;

/**
 *
 * @author David Rico
 */
public class Figura {
 
    private int perimeter = 0;
    private int area = 0;
        
    public int perimeter(int l, int w){
        this.perimeter = perimeter = 2*l + 2*w;
        return perimeter;
    }    

    public int area(int l, int w){
        this.area = area = l*w;
        return area;
    }

    public int getPerimeter() {
        return perimeter;
    }

    public int getArea() {
        return area;
    }
}
