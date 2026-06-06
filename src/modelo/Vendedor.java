package modelo;

/**
 * @author Usuario
 */
public class Proveedor extends Persona {
    public int idProveedor;
    public String empresa;
    public String telefono;
    public String ciudad;

    @Override
    public String tipoDePersona() {
        return "Proveedor";
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Soy el proveedor: " + nombre + " de la empresa " + empresa);
    }
} // <-- Asegúrate de que solo haya UNA llave de cierre aquí al final