package primerparcial;

public class Deduccion implements Concepto {
    private int id;
    private String descripcion;
    private double porcentaje;
    
    public Deduccion(int id, String descripcion, double porcentaje) {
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