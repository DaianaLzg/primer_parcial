/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primerparcial;

import java.util.ArrayList;

public class Fabrica {
    private String nombre;
    private ArrayList<Empleado> empleados;
    
    public Fabrica(String nombre, ArrayList<Empleado> empleados) {
        this.nombre = nombre;
        this.empleados = empleados;
    }
    
    public void listarSueldoAPagarPorEmpleado() {
        System.out.println("Empleado\t\tC.U.I.L.\t\tSueldo a pagar");
        System.out.println("------------------------------------------------------------");
        
        for (Empleado empleado : empleados) {
            double sueldoAPagar = empleado.calcularSueldoAPagar();
            System.out.printf("%s %s\t%s\t\t%.0f%n", 
                empleado.getNombre().toUpperCase(), 
                empleado.getApellido().toUpperCase(),
                empleado.getCuil(),
                sueldoAPagar);
        }
    }
    
    public void mostrarConceptosDeUnEmpleado(String cuil) {
        try {
            Empleado empleadoEncontrado = null;
            
            // Buscar empleado por CUIL
            for (Empleado empleado : empleados) {
                if (empleado.getCuil().equals(cuil)) {
                    empleadoEncontrado = empleado;
                    break;
                }
            }
            
            if (empleadoEncontrado == null) {
                throw new CuilInexistenteException("No existe el empleado con CUIL " + cuil);
            }
            
            // Mostrar conceptos del empleado
            System.out.println("\nConceptos del empleado: " + empleadoEncontrado.getNombre() + " " + 
                             empleadoEncontrado.getApellido());
            System.out.println("id\tDescripción\t\tRemuneración\tDeducción");
            System.out.println("------------------------------------------------------------");
            
            double sueldoBasico = empleadoEncontrado.calcularSueldoBasico();
            double totalRemuneraciones = 0;
            double totalDeducciones = 0;
            double totalBruto = 0;
            
            // Primero calcular remuneraciones para obtener total bruto
            for (Concepto concepto : empleadoEncontrado.getConceptos()) {
                if (concepto instanceof RemunValorFijo || concepto instanceof RemunValorVariable) {
                    double importe = concepto.obtenerImporte(sueldoBasico);
                    totalRemuneraciones += importe;
                }
            }
            
            totalBruto = sueldoBasico + totalRemuneraciones;
            
            // Mostrar sueldo básico
            System.out.printf("-\tBásico\t\t\t%.0f\t\t-%n", sueldoBasico);
            
            // Mostrar cada concepto
            for (Concepto concepto : empleadoEncontrado.getConceptos()) {
                double importe = 0;
                String tipo = "";
                
                if (concepto instanceof RemunValorFijo || concepto instanceof RemunValorVariable) {
                    importe = concepto.obtenerImporte(sueldoBasico);
                    tipo = "remuneracion";
                } else if (concepto instanceof Deduccion) {
                    importe = concepto.obtenerImporte(totalBruto);
                    tipo = "deduccion";
                    totalDeducciones += importe;
                }
                
                if (tipo.equals("remuneracion")) {
                    System.out.printf("%d\t%s\t\t%.0f\t\t-%n", 
                        concepto.getId(), concepto.getDescripcion(), importe);
                } else if (tipo.equals("deduccion")) {
                    System.out.printf("%d\t%s\t\t-\t\t%.0f%n", 
                        concepto.getId(), concepto.getDescripcion(), importe);
                }
            }
            
            double sueldoAPagar = sueldoBasico + totalRemuneraciones - totalDeducciones;
            System.out.println("------------------------------------------------------------");
            System.out.printf("Sueldo a pagar\t\t\t\t\t%.0f%n", sueldoAPagar);
            
        } catch (CuilInexistenteException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public ArrayList<Empleado> obtenerEmpleadosMejorSueldoUnSector(Sector sector) {
        ArrayList<Empleado> empleadosSector = new ArrayList<>();
        double mejorSueldo = 0;
        
        // Primero encontrar el mejor sueldo del sector
        for (Empleado empleado : empleados) {
            if (empleado.getSector() == sector) {
                double sueldo = empleado.calcularSueldoAPagar();
                if (sueldo > mejorSueldo) {
                    mejorSueldo = sueldo;
                }
            }
        }
        
        // Luego agregar todos los empleados que tengan ese sueldo
        for (Empleado empleado : empleados) {
            if (empleado.getSector() == sector && 
                empleado.calcularSueldoAPagar() == mejorSueldo) {
                empleadosSector.add(empleado);
            }
        }
        
        return empleadosSector;
    }
}