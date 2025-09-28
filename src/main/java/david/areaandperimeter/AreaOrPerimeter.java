/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package david.areaandperimeter;

import javax.swing.JOptionPane;

/**
 *
 * @author David Rico
 */
public class AreaOrPerimeter {

    public static void main(String[] args) {
        
        int l = 0;
        int w = 0;
        l = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el largo:"));
        w = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ancho:"));
        
        Figura figura = new Figura();
//If large equals to width, you get the area, else you get periemter
        if (l == w){
            figura.area(l, w);
            System.out.println("Area: " + figura.getArea());
        } else{
            figura.perimeter(l, w);
            System.out.println("Perimetro: " + figura.getPerimeter());
        }
    }
}
