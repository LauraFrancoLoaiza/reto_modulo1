import java.util.Scanner;

public class Validador {

    //Servicios
    public static String informacionServicio(int codigo) {
    switch (codigo) {
        case 1:
            return " 1. Corte de cabello ";

        case 2:
            return " 2. Tinte ";

        case 3:
            return " 3. Manicure ";

        default:
            return "Servicio no válido.";
        }  
    }

    public static int precioServicio(int codigo) {

    switch (codigo) {
        case 1:
            return 25000;

        case 2:
            return 60000;

        case 3:
            return 30000;

        default:
            return 0;
        }
    }

    
    //Validar que las citas sean de 8-17
    public static int horaValida(Scanner sc, String mensaje){
        while (true) {
            System.out.println(mensaje);
            if (sc.hasNextInt()){
                int hora = sc.nextInt();
                sc.nextLine();

                if (hora >= 8 && hora <= 17) {
                return hora;

                } else {
                    System.out.println(" Tu cita debe ser en una hora exacta de 8 - 17 (ejemplo: 10) ");
                }
            }
        }
    }

    //Validar que esa hora no este ocupada
    public static boolean horaOcupadaValidar(int[] horas, int total, int hora) {
    for (int i = 0; i < total ; i++) {
        if (horas[i] == hora) {
            return true; //la hora esta ocupada
        }
    }
    return false;//la hora esta libre
    }

    //Validar que el nombre no lo deje vacio ( nulo ) y quitar espacios al inicio y al final 
    public static String nombreValido (Scanner sc, String mensaje){
        while (true) { 
            System.out.println(mensaje);
            String nombre = sc.nextLine().trim();
            if (!nombre.isEmpty()) {
                return nombre;
            } else {
                System.out.println(" Ingrese su nombre completo por favor ");
            }
        }
    }

    //Validar que el servicio es 1, 2 o 3 
    public static int servicioValido (Scanner sc, String mensaje){
        while (true) { 
            System.out.println(mensaje);
            if (sc.hasNextInt()){
                int servicio = sc.nextInt();
                sc.nextLine();
                
                if (servicio >= 1 && servicio <= 3){
                    return servicio;
                } else {
                System.out.println("Servicio no válido.");
                System.out.println("Servicios disponibles:");
                System.out.println(informacionServicio(1));
                System.out.println(informacionServicio(2));
                System.out.println(informacionServicio(3));
                }
            }
        }
    }

    //Leer entero para el menu
    public static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (sc.hasNextInt()) {
                int valor = sc.nextInt();
                sc.nextLine();
                return valor;
            } else {
                System.out.println("Eso no es un numero entero. Intenta de nuevo.");
                sc.nextLine();
            }
        }
    }
}

