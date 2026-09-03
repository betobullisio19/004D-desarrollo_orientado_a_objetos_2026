package src;

public class Instagram {
    public static void main(String[] args) {
        crearPublicacion();
    }
    
    static void crearPublicacion(){
        Publicacion publicacion = new Publicacion();
        publicacion.setAutor("null");

        System.out.println("el nombre del autor es " + publicacion.getAutor());

        publicacion.getAutor();
    }

}
