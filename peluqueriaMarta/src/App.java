import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 9){
            Menu.mostrarMenu();
            opcion = Menu.leerOpcion(sc);

            switch (opcion){
                case 1:
                    Operaciones.agendar(sc);
                    break;

                case 2:
                    Operaciones.listar();
                    break;

                case 3:
                    Operaciones.cancelarCita(sc);
                    break;

                case 4: 
                    Operaciones.reporteDia();
                    break;

                case 5:
                    Operaciones.buscarCliente(sc);
                    break;

                case 6:
                    Operaciones.editarCita(sc);
                    break;

                case 7:
                    Operaciones.horasDisponibles();
                    break;

                case 8:
                    Operaciones.servicioMasPedido();
                    break;

                case 9:
                    System.out.println("Gracias por usar el gestor. Hasta pronto.");
                    break;

                default:
                    System.out.println("Opcion no valida. Elige entre 1 y 9.");
            }
        }
        sc.close();
    }
}
