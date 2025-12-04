/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primerparcial;

public class RemunValorFijo implements Concepto {
    private int id;
    private String descripcion;
    private double importeFijo;
    private double valorMinimo;
    
    public RemunValorFijo(int id, String descripcion, double importeFijo, double valorMinimo) {
        this.id = id;
        this.descripcion = descripcion;
        this.importeFijo = importeFijo;
        this.valorMinimo = valorMinimo;
    }
    
    @Override
    public double obtenerImporte(double valor) {
        if (valor >= valorMinimo) {
            return importeFijo;
        }
        return 0;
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