import java.util.Scanner;

public class proyectoFar {




    static Scanner escaner = new Scanner(System.in);

    public static void main(String[] args) {
        String nombre;
        String contrasena;
        int conEmpleado;
        int nomEmpleado;
        int opcion;
        int contador=0;
        boolean bandera=false;
        int existencias;
        double preciosMedicamento;
        String nommbreMedicamento;


        nomEmpleado=empleados().length;
        conEmpleado = contrasenaCorrecta().length;
        nombre = nombreEmpleado();
        contrasena = contrasena();
        todoCorrecto=contraCorrec(contrasena,conEmpleado,nombre);

        if (!todoCorrecto) {
        do {
            System.out.println("Datos incorrectos");
            nombre = nombreEmpleado();
            contrasena = contrasena();
            todoCorrecto = contraCorrec(contrasena, conEmpleado, nombre);
            contador++;
        } while (!todoCorrecto && contador < 3);}
        if (todoCorrecto) {

            do  {
                menu(nombre);
                System.out.printf("");
                opcion = opcion();
                switch (opcion) {
                    case 1:
                        registrarMedicamento();
                        break;
                    case 2:

                        buscarMedicamento();

                        break;
                    case 3:
                        modificarMedicamento();
                        break;
                    case 4: comprarMedicamento();
                        break;
                    case 5: venderMedicamento();
                        break;
                    case 6: consultarInventario();
                        break;
                    case 7:     consultarEstadisticas();
                        break;
                    default:
                        System.out.printf("numero mal ingresaado intente otra vez");
                        break;
                }
            }while (opcion!=8);
            consultarEstadisticas();
            System.out.printf("\ngracias por utilizar nuestro sistema");
            System.out.printf("\nsecion cerrada correctamente");
            System.out.printf("\nhasta luego");
        }

    }






public static int numMedicamento (){
    System.out.printf("\nen que numero deseas agregar el medicamento");
    return escaner.nextInt();
}
    public static double presios(){
        System.out.printf("\ncual es el precio del medicamento");
      return escaner.nextDouble();
    };
    public static int existencias(){
        System.out.printf("\ncual les son las unidades del medicamento");
        return escaner.nextInt();
    };
    public static String nombreMedicamento(){
        System.out.printf("\nQue medicamento deseas agregar");
        return escaner.nextLine();
    }
    public static String nombreEmpleado() {
        System.out.println("\nPor favor escriba el nombre del empleado");
        return escaner.nextLine();
    }
    public static int opcion() {
        System.out.println("Por favor escriba su la opcion");
        return escaner.nextInt();
    }

    public static String contrasena() {
        System.out.println("Por favor escriba su contraseña");
        return escaner.nextLine();
    }

    public static String[] empleados() {
        String[] empleados = new String[5];
        empleados[0] = "luis";
        empleados[1] = "mesi";
        empleados[2] = "hector";
        empleados[3] = "cris";
        empleados[4] = "daniel";
        return empleados;
    }

    public static String[] contrasenaCorrecta() {
        String[] contrasenaC = new String[5];
        contrasenaC[0] = "luis";
        contrasenaC[1] = "mesi";
        contrasenaC[2] = "hector";
        contrasenaC[3] = "cris";
        contrasenaC[4] = "daniel";

        return contrasenaC;
    }


    public static boolean contraCorrec(String contrasena, int conEmpleado,String nombre) {
        String[] listaContra = contrasenaCorrecta();
        String[] listanom=empleados();
        for (int i = 0; i < conEmpleado; i++) {
            if (listaContra[i].equals(contrasena)&&listanom[i].equals(nombre)) {
                return true;
            }
        }

        return false;
    }
    static boolean todoCorrecto = false;

    static int ventas=0;

    static public String[] medicamentos(){
        String[] medicamentos=new String[15];
        medicamentos[0] = "Paracetamol";
        medicamentos[1] = "Ibuprofeno";
        medicamentos[2] = "Naproxeno";
        medicamentos[3] = "Loratadina";
        medicamentos[4] = "Cetirizina";
        medicamentos[5] = "Omeprazol";
        medicamentos[6] = "Amoxicilina";
        medicamentos[7] = "Metformina";
        medicamentos[8] = "Losartán";
        medicamentos[9] = "Salbutamol";
        medicamentos[10] ="";
        medicamentos[11] ="";
        medicamentos[12] ="";
        medicamentos[13] ="";
        medicamentos[14] ="";
        return medicamentos;
    };
    static public double[] precioMedicamentos( ){
        double[] precio = new double[15];

        precio[0] = 25.00;  // Paracetamol
        precio[1] = 38.50;  // Ibuprofeno
        precio[2] = 45.00;  // Naproxeno
        precio[3] = 32.00;  // Loratadina
        precio[4] = 40.00;  // Cetirizina
        precio[5] = 55.00;  // Omeprazol
        precio[6] = 78.00;  // Amoxicilina
        precio[7] = 48.50;  // Metformina
        precio[8] = 62.00;  // Losartán
        precio[9] = 95.00;  // Salbutamol
        precio[10]=0;
        precio[11]=0;
        precio[12]=0;
        precio[13]=0;
        precio[14]=0;
        return precio;
    }
    static public int[] inventarioMedicamentos(){
        int[] inventario = new int[15];

        inventario[0] = 50;  // Paracetamol
        inventario[1] = 35;  // Ibuprofeno
        inventario[2] = 20;  // Naproxeno
        inventario[3] = 18;  // Loratadina
        inventario[4] = 24;  // Cetirizina
        inventario[5] = 40;  // Omeprazol
        inventario[6] = 15;  // Amoxicilina
        inventario[7] = 30;  // Metformina
        inventario[8] = 22;  // Losartán
        inventario[9] = 12;  // Salbutamol
        inventario[10]=0;
        inventario[11]=0;
        inventario[12]=0;
        inventario[13]=0;
        inventario[14]=0;
        return inventario;
    };
    public static void menu(String nombre){
        System.out.printf("Bienvenido " + nombre +
                "\n que deseas realizar" +
                "\n1.-Registrar medicamento" +
                "\n2.-Buscar medicamento" +
                "\n3.-Modificar medicamento o precio" +
                "\n4.-Registrar compra de medicamentos"
                + "\n5.-Realizar venta"
                + "\n6.-Consular inventario"
                + "\n7.-Consultar estadisticas"
                + "\n8.-Salir");
    }
    public static void buscarMedicamento() {
        String nombre;
        boolean encontrado = false;

        System.out.println("¿Que medicamento desea buscar?");
        nombre = escaner.next();

        for (int i = 0; i < munMedicamentos.length; i++) {
            if (munMedicamentos[i].equalsIgnoreCase(nombre)) {
                System.out.println("Medicamento: " + munMedicamentos[i]);
                System.out.println("Codigo: " + (i+1)   );
                System.out.println("Precio: $" + munPrecios[i]);
                System.out.println("Existencias: " + munInventario[i]);

                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Medicamento no encontrado");
        }
    }
    public static void modificarMedicamento() {
        String nombre;
        boolean encontrado = false;

        System.out.println("¿Que medicamento desea modificar?");
        nombre = escaner.next();

        for (int i = 0; i < munMedicamentos.length; i++) {
            if (munMedicamentos[i].equalsIgnoreCase(nombre)) {

                System.out.println("Medicamento: " + munMedicamentos[i]);
                System.out.println("Precio actual: " + munPrecios[i]);
                System.out.println("Existencias: " + munInventario[i]);

                System.out.println("Ingrese el nuevo nombre");
                munMedicamentos[i] = escaner.next();

                System.out.println("Ingrese el nuevo precio");
                munPrecios[i] = escaner.nextDouble();

                System.out.println("Ingrese las nuevas existencias");
                munInventario[i] = escaner.nextInt();

                encontrado = true;
                System.out.println("Medicamento modificado correctamente");
            }
        }

        if (!encontrado) {
            System.out.println("Medicamento no encontrado");
        }
    }
    public static void registrarMedicamento() {
        int lugar;
        boolean disponible = false;

        System.out.println("Medicamentos actuales:");

        for (int i = 0; i < munMedicamentos.length; i++) {

            if (!munMedicamentos[i].equals("")) {
                System.out.println(i + ".- " + (munMedicamentos[i]+1)
                        + " - Ocupado");
            }

            if (munMedicamentos[i].equals("")) {
                System.out.println((i+1) + ".- Disponible");
                disponible = true;
            }
        }

        if (!disponible) {
            System.out.println("El inventario esta lleno");
            return;
        }

        do {
            System.out.println("Seleccione un lugar");
            lugar = escaner.nextInt()-1;

            if (lugar < 0 || lugar >= munMedicamentos.length) {
                System.out.println("Lugar inexistente");
                continue;
            }

            if (!munMedicamentos[lugar].equals("")) {
                System.out.println("Ese lugar esta ocupado");
                continue;
            }

            break;

        } while (true);

        System.out.println("Ingrese el nombre del medicamento");
        escaner.nextLine();
        munMedicamentos[lugar] = escaner.nextLine();

        do {
            System.out.println("Ingrese el precio");
            munPrecios[lugar] = escaner.nextDouble();
        } while (munPrecios[lugar] <= 0);

        do {
            System.out.println("Ingrese las existencias");
            munInventario[lugar] = escaner.nextInt();
        } while (munInventario[lugar] < 0);

        System.out.println("Medicamento registrado correctamente");
    }
    public static void comprarMedicamento() {
        String nombre;
        int cantidad;
        boolean encontrado = false;

        System.out.println("Medicamentos disponibles:");

        for (int i = 0; i < munMedicamentos.length; i++) {
            if (!munMedicamentos[i].equals("")) {
                System.out.println(munMedicamentos[i]
                        + " - Existencias: " + munInventario[i]);
            }
        }

        System.out.println("¿Que medicamento desea comprar?");
        nombre = escaner.next();

        for (int i = 0; i < munMedicamentos.length; i++) {
            if (munMedicamentos[i].equalsIgnoreCase(nombre)) {

                System.out.println("Existencias actuales: "
                        + munInventario[i]);

                do {
                    System.out.println("Ingrese la cantidad comprada");
                    cantidad = escaner.nextInt();
                } while (cantidad <= 0);

                munInventario[i] = munInventario[i] + cantidad;

                System.out.println("Compra registrada correctamente");
                System.out.println("Nuevas existencias: "
                        + munInventario[i]);
                unidadesCompradas[i] = unidadesCompradas[i] + cantidad;

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Medicamento no encontrado");
        }
    }
    public static void venderMedicamento() {
        String nombre;
        String confirmar;
        int cantidad;
        int posicion;
        double total = 0;
        int[] carrito = new int[munMedicamentos.length];

        System.out.println("Medicamentos disponibles:");

        for (int i = 0; i < munMedicamentos.length; i++) {
            if (!munMedicamentos[i].equals("")) {
                System.out.println(munMedicamentos[i]
                        + " - Precio: $" + munPrecios[i]
                        + " - Existencias: " + munInventario[i]);
            }
        }

        escaner.nextLine();

        while (true) {
            posicion = -1;

            System.out.println("Ingrese el medicamento");
            System.out.println("Escriba fin para terminar");
            nombre = escaner.nextLine();

            if (nombre.equalsIgnoreCase("fin")) {
                break;
            }

            for (int i = 0; i < munMedicamentos.length; i++) {
                if (munMedicamentos[i].equalsIgnoreCase(nombre)
                        && !nombre.equals("")) {
                    posicion = i;
                    break;
                }
            }

            if (posicion == -1) {
                System.out.println("Medicamento no encontrado");
                continue;
            }

            do {
                System.out.println("Ingrese la cantidad a vender");
                cantidad = escaner.nextInt();

                System.out.println("Existencias disponibles: "
                        + munInventario[posicion]);


            } while (cantidad < 0
                    || cantidad > munInventario[posicion]);

            carrito[posicion] = cantidad;
            escaner.nextLine();
        }

        System.out.println("Resumen de la venta:");

        for (int i = 0; i < carrito.length; i++) {
            if (carrito[i] > 0) {
                System.out.println(munMedicamentos[i]
                        + " x " + carrito[i]
                        + " = $" + carrito[i] * munPrecios[i]);

                total = total + carrito[i] * munPrecios[i];

            }
        }

        if (total == 0) {
            System.out.println("No hay productos para vender");
            return;
        }

        System.out.println("Total: $" + total);
        System.out.println("¿Confirmar venta? Si/No");
        confirmar = escaner.nextLine();

        if (!confirmar.equalsIgnoreCase("si")) {
            System.out.println("Venta cancelada");
            return;
        }

        for (int i = 0; i < carrito.length; i++) {
            munInventario[i] = munInventario[i] - carrito[i];
            unidadesVendidas[i] = unidadesVendidas[i] + carrito[i];
        }

        ventas++;
        totalVentas = totalVentas + total;

        ventas++;

        System.out.println("Venta realizada correctamente");
        System.out.println("Total cobrado: $" + total);
    }
    public static void consultarInventario() {
        int totalMedicamentos = 0;
        int totalUnidades = 0;

        System.out.println("===== INVENTARIO =====");

        for (int i = 0; i < munMedicamentos.length; i++) {
            if (!munMedicamentos[i].equals("")) {

                System.out.println("Codigo: " + i);
                System.out.println("Medicamento: " + munMedicamentos[i]);
                System.out.println("Precio: $" + munPrecios[i]);
                System.out.println("Existencias: " + munInventario[i]);
                System.out.println("--------------------");

                totalMedicamentos++;
                totalUnidades = totalUnidades + munInventario[i];
            }
        }

        System.out.println("Medicamentos registrados: " + totalMedicamentos);
        System.out.println("Total de unidades: " + totalUnidades);
        System.out.println("Espacios disponibles: "
                + (munMedicamentos.length - totalMedicamentos));
    }
    public static void consultarEstadisticas() {
        int totalVendidas = 0;
        int totalCompradas = 0;
        int mayorVenta = 0;
        String masVendido = "Ninguno";

        System.out.println("===== ESTADISTICAS =====");

        for (int i = 0; i < munMedicamentos.length; i++) {

            if (!munMedicamentos[i].equals("")) {
                System.out.println(munMedicamentos[i]);
                System.out.println("Unidades vendidas: "
                        + unidadesVendidas[i]);
                System.out.println("Unidades compradas: "
                        + unidadesCompradas[i]);
                System.out.println("--------------------");
            }

            totalVendidas = totalVendidas + unidadesVendidas[i];
            totalCompradas = totalCompradas + unidadesCompradas[i];

            if (unidadesVendidas[i] > mayorVenta) {
                mayorVenta = unidadesVendidas[i];
                masVendido = munMedicamentos[i];
            }
        }

        System.out.println("===== RESUMEN GENERAL =====");
        System.out.println("Ventas realizadas: " + ventas);
        System.out.println("Ingresos totales: $" + totalVentas);
        System.out.println("Unidades vendidas: " + totalVendidas);
        System.out.println("Unidades compradas: " + totalCompradas);
        System.out.println("Medicamento mas vendido: " + masVendido);
        System.out.println("Cantidad vendida: " + mayorVenta);
    }
static int[] munInventario=inventarioMedicamentos();
static String[] munMedicamentos=medicamentos();
static double[] munPrecios=precioMedicamentos();
static int munNumeroMedicamento;
    static int[] unidadesVendidas = new int[15];
    static int[] unidadesCompradas = new int[15];
    static double totalVentas = 0;


}