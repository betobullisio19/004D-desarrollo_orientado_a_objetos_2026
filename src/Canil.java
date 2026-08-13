public class Canil {
    
    public static void main(String[] args) {
        System.out.println("Bienvenido a canil");
        
        Perro perro_del_profe = new Perro();
        
        perro_del_profe.nombre = "gimli";
        perro_del_profe.edad = 6;
        perro_del_profe.peso = 40;
        perro_del_profe.Tinene_vacuna = false;

        Perro perro_de_alberto = new Perro();

        perro_de_alberto.nombre = "lucas";
        perro_de_alberto.edad = 16;
        perro_de_alberto.peso = 40;
        perro_de_alberto.Tinene_vacuna = true;
        
        Perro perro_de_paloma = new Perro();

        perro_de_paloma.nombre = "pepa";
        perro_de_paloma.edad = 17;
        perro_de_paloma.peso = 60;
        perro_de_paloma.Tinene_vacuna = true;


        if(perro_del_profe.edad > 2){

            System.out.println("el perro del profesor tiene mas de dos años");
        }
        
        else{
            System.out.println("el perro del profe tiene menos de 2 años");
        }
        
        if(perro_de_paloma.peso < 20){
            System.out.println("el perro tiene un peso menor a 20 kilogramos");
        }
        
        else{
            System.out.println("el perro tiene un peso mayor a 20 kilogramos(esta guaton)");
        }
        
        System.out.println("Gracias por su visita");
    }

}

