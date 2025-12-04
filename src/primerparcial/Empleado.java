/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primerparcial;

import java.util.ArrayList;

public class Empleado {
    private String cuil;
    private String nombre;
    private String apellido;
    private Sector sector;
    private double valorBase;
    private ArrayList<Concepto> conceptos;
    
    public Empleado(String cuil, String nombre, String apellido, Sector sector, 
                   double valorBase, ArrayList<Concepto> conceptos) {
        this.cuil = cuil;
        this.nombre = nombre;
        this.apellido = apellido;
        this.sector = sector;
        this.valorBase = valorBase;
        this.conceptos = conceptos;
    }
    
    public double calcularSueldoBasico() {
        return valorBase * sector.getCoeficiente();
    }
    
    public double calcularTotalBruto() {
        double sueldoBasico = calcularSueldoBasico();
        double totalRemuneraciones = 0;
        
        for (Concepto concepto : conceptos) {
            if (concepto instanceof RemunValorFijo || concepto instanceof RemunValorVariable) {
                double importe = concepto.obtenerImporte(sueldoBasico);
                totalRemuneraciones += importe;
            }
        }
        
        return totalRemuneraciones;
    }
    
    public double calcularSueldoAPagar() {
        double sueldoBasico = calcularSueldoBasico();
        double totalRemuneraciones = 0;
        double totalDeducciones = 0;
        double totalBruto = 0;
        
        // Primero calcular remuneraciones para obtener el total bruto
        for (Concepto concepto : conceptos) {
            if (concepto instanceof RemunValorFijo || concepto instanceof RemunValorVariable) {
                double importe = concepto.obtenerImporte(sueldoBasico);
                totalRemuneraciones += importe;
            }
        }
        
        totalBruto = sueldoBasico + totalRemuneraciones;
        
        // Luego calcular deducciones sobre el total bruto
        for (Concepto concepto : conceptos) {
            if (concepto instanceof Deduccion) {
                double importe = concepto.obtenerImporte(totalBruto);
                totalDeducciones += importe;
            }
        }
        
        return sueldoBasico + totalRemuneraciones - totalDeducciones;
    }
    
    // Getters
    public String getCuil() {
        return cuil;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public Sector getSector() {
        return sector;
    }
    
    public ArrayList<Concepto> getConceptos() {
        return conceptos;
    }
    
    @Override
    public String toString() {
        return nombre.toUpperCase() + " " + apellido.toUpperCase() + " - CUIL: " + cuil;
    }
}
