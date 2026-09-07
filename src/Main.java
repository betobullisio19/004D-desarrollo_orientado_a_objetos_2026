import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean mostrarMenu = true;
        Scanner scn = new Scanner(System.in);
        ArrayList<String> autores = new ArrayList<>();
        while(mostrarMenu){
            System.err.println("Menu instagram");
            System.err.println("1.- añadir autor");
            System.err.println("2.- ver autores ");
            System.err.println("3.- salir");
        
            System.err.println("registra tu pocion: ");
            String opcion_elegida = scn.nextLine();

            switch (opcion_elegida) {
                case "1":
                    añadirAutor(scn, autores);
                    
                    break;
            
                default:
                    break;

                case "2":
                    for(String autor : autores)
                        System.err.println("el autor se llama: "+ autor);
                    
                    break;

        
                case "3":
                    System.err.println("chao me voy a las fondas uuuuuuuuuuyui");
                    
                    break;

            }}
        
        
        
        }

        static void añadirAutor(Scanner scn, ArrayList <String> autores){

            System.err.println("añade tu el nombre de tu autor");

            String nombre_del_autor = scn.nextLine();

            if (autores.add(nombre_del_autor)){
                System.err.println("se agrego correctamente");
            }
            else{
                System.err.println("no se pudo agreagr el autor");
            }
        


    }
}
