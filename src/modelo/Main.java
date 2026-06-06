package modelo;

/**
 *
 * @author Usuario
 */
public class Main {
    public static void main(String[] args) {
        // PRODUCTO 
        Producto p1 = new Producto();
        p1.codigo = "A100";
        p1.nombre = "AsusTUF";
        p1.precio = 100.00;
        p1.marca = "Asus";
        p1.stock = 10;

        Producto p2 = new Producto();
        p2.codigo = "B100";
        p2.nombre = "S23plus";
        p2.precio = 400.00;
        p2.marca = "Samsung";
        p2.stock = 5;

        Producto p3 = new Producto();
        p3.codigo = "C100";
        p3.nombre = "TV";
        p3.precio = 250.00;
        p3.marca = "Sony";
        p3.stock = 30;

        Producto p4 = new Producto();
        p4.codigo = "D100";
        p4.nombre = "Tuf";
        p4.precio = 35.00;
        p4.marca = "Asus";
        p4.stock = 8;
        
        Producto p5 = new Producto();
        p5.codigo = "E100";
        p5.nombre = "Impresora";
        p5.precio = 190.0;
        p5.marca = "Epson";
        p5.stock = 2;

// CLASE PROVEEDOR 
        Proveedor prov1 = new Proveedor();
        prov1.idProveedor = 1;
        prov1.nombre = "Juan";
        prov1.empresa = "Importaciones Ibarra.";
        prov1.telefono = "0999999991";
        prov1.ciudad = "Ibarra";

        Proveedor prov2 = new Proveedor();
        prov2.idProveedor = 2;
        prov2.nombre = "Ana";
        prov2.empresa = "Tech";
        prov2.telefono = "0999999992";
        prov2.ciudad = "Quito";

        Proveedor prov3 = new Proveedor();
        prov3.idProveedor = 3;
        prov3.nombre = "Alan";
        prov3.empresa = "Almatech";
        prov3.telefono = "0999999993";
        prov3.ciudad = "Guayaquill";

        Proveedor prov4;
        prov4 = new Proveedor();
        prov4.idProveedor = 4;
        prov4.nombre = "Kevin";
        prov4.empresa = "MegaTech";
        prov4.telefono = "0999999994";
        prov4.ciudad = "Ibarra";

        Proveedor prov5;
        prov5 = new Proveedor();
        prov5.idProveedor = 5;
        prov5.nombre = "Karla";
        prov5.empresa = "ImportMas";
        prov5.telefono = "0999999995";
        prov5.ciudad = "Loja";

        // CLASE CLIENTE 
        
        Cliente c1 = new Cliente();
        c1.cedula = "1711111111";
        c1.nombre = "Juan";
        c1.apellido = "Perez";
        c1.correo = "juan@mail.com";
        c1.celular = "0988888881";

        Cliente c2 = new Cliente();
        c2.cedula = "1722222222";
        c2.nombre = "Miriam";
        c2.apellido = "Silva";
        c2.correo = "maria@mail.com";
        c2.celular = "0988888882";

        Cliente c3 = new Cliente();
        c3.cedula = "1733333333";
        c3.nombre = "Pedro";
        c3.apellido = "Farianango";
        c3.correo = "pedro@mail.com";
        c3.celular = "0988888883";

        Cliente c4;
        c4 = new Cliente();
        c4.cedula = "1744444444";
        c4.nombre = "Camila";
        c4.apellido = "Lopez";
        c4.correo = "lucia@mail.com";
        c4.celular = "0988888884";

        Cliente c5;
        c5 = new Cliente();
        c5.cedula = "1755555555";
        c5.nombre = "Jimmy";
        c5.apellido = "Torres";
        c5.correo = "diego@mail.com";
        c5.celular = "0988888885";

        // CLASE VENDEDOR
        
        Vendedor v1 = new Vendedor();
        v1.idVendedor = 101;
        v1.nombre = "Edgar";
        v1.apellido = "Sayai";
        v1.turno = "Mañana";
        v1.sueldo = 460.0;

        Vendedor v2 = new Vendedor();
        v2.idVendedor = 102;
        v2.nombre = "Jorge";
        v2.apellido = "Amaya";
        v2.turno = "Tarde";
        v2.sueldo = 460.0;

        Vendedor v3 = new Vendedor();
        v3.idVendedor = 103;
        v3.nombre = "Joel";
        v3.apellido = "Castro";
        v3.turno = "Mañana";
        v3.sueldo = 500.0;

        Vendedor v4;
        v4 = new Vendedor();
        v4.idVendedor = 104;
        v4.nombre = "Ashley";
        v4.apellido = "Estela";
        v4.turno = "Tarde";
        v4.sueldo = 480.0;

        Vendedor v5;
        v5 = new Vendedor();
        v5.idVendedor = 105;
        v5.nombre = "Andres";
        v5.apellido = "Morales";
        v5.turno = "Noche";
        v5.sueldo = 550.0;

        System.out.println("--- Datos Cargados Correctamente ---");
        System.out.println("Producto 1: " + p1.nombre + " - Precio: " + p1.precio);
        System.out.println("Cliente 1: " + c1.nombre + " " + c1.apellido);
        System.out.println("Vendedor 4: " + v4.nombre + " " + v4.apellido);
        
     System.out.println("\n--- PRUEBA DE HERENCIA, CLASE ABSTRACTA E INTERFAZ ---");
        System.out.println("Tipo: " + c1.tipoDePersona());
        c1.mostrarDetalle(); 
        
        System.out.println("Tipo: " + prov1.tipoDePersona());
        prov1.mostrarDetalle(); 
        
        System.out.println("Tipo: " + v5.tipoDePersona());
        v5.mostrarDetalle(); 
    }   
}
