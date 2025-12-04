/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package primerparcial;

public enum Sector {
    ADMINISTRACION(1.2),
    VENTAS(1.15),
    PRODUCCION(1.1);
    
    private double coeficiente;
    
    private Sector(double coeficiente) {
        this.coeficiente = coeficiente;
    }
    
    public double getCoeficiente() {
        return coeficiente;
    }
}