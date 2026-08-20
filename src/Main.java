import java.util.Scanner;



public class Main {

  public static void main(String[] args) {

    mostrarMenu();



  }

  static void mostrarMenu(){



        String opcion_elegida;

        Scanner scanner = new Scanner(System.in);

        boolean iniciar_menu = true;

        System.out.println("**BIENVENIDOS AL MUNDO DE WESTEROS");

        Personaje personaje_jugador = new Personaje();


        while (iniciar_menu) {

        

        System.out.println("1.- Crear personaje");

        System.out.println("2.- Ver personaje");

        System.out.println("3.- Salir");



        System.out.print("Por favor ingrese una opción: ");



        opcion_elegida = scanner.nextLine();



        System.out.print("La opcion escogida por el usuario es: " + opcion_elegida);



    //Este sirve para hacer acciones en funcion de un valor o sus posibles valores

        switch (opcion_elegida) {

            case "1":

                System.out.println("CREACIÓN DE PERSONAJE");
                

                System.out.println("¿como llamaras a tu heroe?");
                personaje_jugador.nombre = scanner.nextLine();
                System.out.println("el nombre del personaje es: "+ personaje_jugador.nombre);
                
                System.out.println("¿como se apellida tu heroe?");
                personaje_jugador.apellido = scanner.nextLine();
                
                System.out.println("¿indique la vida del heroe?");
                
                personaje_jugador.setearVida( Integer.parseInt(scanner.nextLine()) );
                
                System.out.println("asignarle la vida al personaje");
                personaje_jugador.setear_edad(Integer.parseInt(scanner.nextLine()));
               
                break;

             case "2":

             System.out.println("VER PERSONAJE");
             System.out.println("nombre: "+ personaje_jugador.nombre);
             System.out.println("apellido: "+ personaje_jugador.apellido);
             System.out.println("vida: "+ personaje_jugador.verVida());
             System.out.println("la edad del personaje es: " + personaje_jugador.veredad());


                break;

            case "3":

             System.out.println("GRACIAS POR JUGAR");

            iniciar_menu = false;

            break;

     

      default:

        System.out.println("POR FAVOR INGRESE UNA DE LAS OPCIONES PERMITIDAS");

        break;

    }

    }

  }





}
