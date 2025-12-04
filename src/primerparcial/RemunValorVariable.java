/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primerparcial;

public class RemunValorVariable implements Concepto {
    private int id;
    private String descripcion;
    private double porcentaje;
    
    public RemunValorVariable(int id, String descripcion, double porcentaje) {
        this.id = id;
        this.descripcion = descripcion;
        this.porcentaje = porcentaje;
    }
    
    @Override
    public double obtenerImporte(double valor) {
        return valor * (porcentaje / 100);
    }
    
    @Override
    public int getId() {
        return id;
    }
    
    @Override
    public String getDescripcion() {
        return descripcion;
    }
}