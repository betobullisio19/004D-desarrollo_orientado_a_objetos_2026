package src;
public  class Publicacion{
    private String id;
    private  String autor;
    private String fechaCreacion;
    private int likes;
    protected boolean esta_activa; 

    Publicacion(String id, String autor){
        this.id = id;
        this.autor = autor;
        this.likes = 0;

    }



    void setAutor(String nombre){
        if(nombre.length() > 20){
            System.out.println("porfa acorta tu nombre maximo 20 caracteres");

        }
        else{
            this.autor = nombre;
        }
    }
    public String getAutor(){
        return this.autor;
    }

        
    
    public void darlike(){
        this.likes = this.likes + 1;
    }

    public int getlikes(){
        return this.likes;
    }

}
