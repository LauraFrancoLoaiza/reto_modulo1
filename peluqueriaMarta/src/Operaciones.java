import java.util.Scanner;

public class Operaciones {

    static boolean hayCitas = false;

    //Constante con el cupo maximo
    static final int MAX = 10;

    //Arreglos para:
    //los nombres de los clientes
    //las horas de las citas
    //los codigos de servicios de cada cliente
    static String[] nombres = new String[MAX];
    static int[] horas = new int[MAX];
    static int[] codigoServicio = new int[MAX];
    
    //Contador de cuantas reservas hay
    static int total = 0;

    //Metodo para agendar
    public static void agendar (Scanner sc){
        if ( total == MAX ){
            System.out.println("Citas del dia llenas, no se pueden agendar mas citas HOY ");
            return;
        }
            nombres[total] = Validador.nombreValido(sc, " Nombre del cliente: ");

            int hora = Validador.horaValida(sc, "Hora de la cita: ");

        if (Validador.horaOcupadaValidar(horas, total, hora)) {
            System.out.println("Error: Esa hora ya está ocupada.");
            return;
        }

        horas[total] = hora;

        codigoServicio[total] = Validador.servicioValido(sc,"Digite el servicio que desea: \n"+ Validador.informacionServicio(1) + Validador.precioServicio(1)+ "\n "+
            Validador.informacionServicio(2) + Validador.precioServicio(2) + "\n "+
            Validador.informacionServicio(3) +  Validador.precioServicio(3));
        
        total++;
        System.out.println(" Cita registrada correctamente.");
    }  
    
    //Metodo para listar
    public static void listar() {
        if (total == 0) {
            System.out.println("Aun no hay citas registradas");
            return;
        }

        System.out.println("--- AGENDA DE CITAS ---");

        for (int i = 0; i < total; i++) {
            System.out.println("Reserva:" + (i + 1) 
                + "\n | Nombre: " + nombres[i]
                + "\n | Hora: " + horas[i] + ":00"
                + "\n | Servicio: " +  Validador.informacionServicio(codigoServicio[i]));
            System.out.println("--------------------------------");
        }
    }

    //Metodo para cancelar
    public static void cancelarCita(Scanner sc) {

    if (total == 0) {
        System.out.println("No hay citas reservadas.");
        return;
    }

    listar();

    System.out.print("Número de la cita a cancelar: ");
    int can = sc.nextInt();
    sc.nextLine();

    if (can < 1 || can > total) {
        System.out.println("Ese número de cita no existe.");
        return;
    }

    for (int i = can - 1; i < total - 1; i++) {
        nombres[i] = nombres[i + 1];
        horas[i] = horas[i + 1];
        codigoServicio[i] = codigoServicio[i + 1];
    }

    nombres[total - 1] = null;
    horas[total - 1] = 0;
    codigoServicio[total - 1] = 0;

    total--;

    System.out.println("Cita cancelada correctamente.");
    }

    public static void reporteDia() {
        if (total == 0) {
            System.out.println("Aun no hay citas registradas.");
            return;
        }

        double suma = 0;
    
        for (int i = 0; i < total; i++) {
            suma += Validador.precioServicio(codigoServicio[i]);
        }

        System.out.println("------ REPORTE DEL DÍA ------");
        System.out.println("Total de citas: " + total);
        System.out.println("Valor total de la agenda de citas: " + suma);
    }

    //Buscar por cliente 
    public static void buscarCliente(Scanner sc) {
    if (total == 0) {
        System.out.println("No hay citas registradas.");
        return;
    }

    System.out.print("Ingrese el nombre del cliente: ");
    String buscar = sc.nextLine();

    boolean encontrado = false;

    for (int i = 0; i < total; i++) {
        if (nombres[i].equalsIgnoreCase(buscar)) {
            System.out.println("\nCita encontrada:");
            System.out.println("Nombre: " + nombres[i]);
            System.out.println("Hora: " + horas[i] + ":00");
            System.out.println("Servicio: " + Validador.informacionServicio(codigoServicio[i]));
            encontrado = true;
        }
    }

    if (!encontrado) {
        System.out.println("Ese cliente no tiene citas.");
    }
    }

    //editar cita
    public static void editarCita(Scanner sc){
    if (total == 0) {
        System.out.println("No hay citas reservadas.");
        return;
    }

    listar();

    System.out.print("Número de la cita a editar: ");
    int edi = sc.nextInt();
    sc.nextLine();

    if (edi < 1 || edi > total) {
        System.out.println("Ese número de cita no existe.");
        return;
    }

    int nuevaHora = Validador.horaValida(sc, "Nueva hora de la cita: ");

    if (Validador.horaOcupadaValidar(horas, total, nuevaHora)) {
        System.out.println("Esa hora no está disponible.");
        return;
    }

    horas[edi - 1] = nuevaHora;

    System.out.println("Cita editada correctamente.");
    }

    //Ver horas disponibles
    public static void horasDisponibles() {

    if (total == 10) {
        System.out.println("No hay horas disponibles.");
        return;
    }

    System.out.println("---HORARIO PARA CITAS DISPONIBLE---");

    for (int hora = 8; hora <= 17; hora++) {
        boolean ocupada = false;
        for (int i = 0; i < total; i++) {
            if (horas[i] == hora) {
                ocupada = true;
                break;
            }
        }

        if (!ocupada) {
            System.out.println(hora + ":00");
        }
    }
    }

    //Mostrar el servicio mas pedido
    public static void servicioMasPedido(){

    if (total == 0) {
        System.out.println("No hay citas.");
        return;
    }

    int corte = 0;
    int tinte = 0;
    int manicure = 0;

    for (int i = 0; i < total; i++) {

        switch (codigoServicio[i]) {

            case 1:
                corte++;
                break;

            case 2:
                tinte++;
                break;

            case 3:
                manicure++;
                break;
        }
    }

    if (corte >= tinte && corte >= manicure) {

        System.out.println("Servicio más pedido:");
        System.out.println("Corte de cabello (" + corte + " citas)");

    } else if (tinte >= corte && tinte >= manicure) {

        System.out.println("Servicio más pedido:");
        System.out.println("Tinte (" + tinte + " citas)");

    } else {

        System.out.println("Servicio más pedido:");
        System.out.println("Manicure (" + manicure + " citas)");
    }
    }
}


    