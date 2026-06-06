package modelo;

public class Vendedor extends Persona {
    public int idVendedor;
    public String apellido;
    public String turno;
    public double sueldo;

    @Override
    public String tipoDePersona() {
        return "Vendedor";
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Soy el vendedor: " + nombre + " " + apellido + " (Turno: " + turno + ")");
    }
}