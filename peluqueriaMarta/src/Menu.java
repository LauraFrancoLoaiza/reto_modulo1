import java.util.Scanner;

public class Menu {

    static void mostrarMenu(){
        System.out.println();
        System.out.println("---BIENVENIDO A MARTA PELUQUERIA---");
        System.out.println("1. Agendar una cita");
        System.out.println("2. Listar todas las citas del día");
        System.out.println("3. Cancelar una cita");
        System.out.println("4. Ver el reporte del día");
        System.out.println("5. Buscar por cliente ");
        System.out.println("6. Editar hora de cita ");
        System.out.println("7. Ver horas disponibles ");
        System.out.println("8. Servicio mas pedido ");
        System.out.println("9. Salir");
    }

    static int leerOpcion(Scanner sc){
        return Validador.leerEntero(sc, "Digite una opcion: ");
    }
}

