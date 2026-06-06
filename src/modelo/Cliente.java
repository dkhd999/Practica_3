package modelo;

/**
 * @author Usuario
 */
public class Cliente extends Persona {
    public String cedula;
    public String apellido;
    public String correo;
    public String celular;

    @Override
    public String tipoDePersona() {
        return "Cliente";
    }

    public void mostrarDetalle() {
        System.out.println("Soy el cliente: " + nombre + " " + apellido);
    }
}