public class Main {
    public static void main(String[] args){
        Persona persona1 = new Persona("Alexander", "Gonzalez Castillo");
        Persona persona2 = new Persona("John", "Smith");
        Mascota mascota = new Mascota("Coco", "Perro", "11");
        MaquinaSoldar soldadora = new MaquinaSoldar("Eastwood", "E456Y", "5W", new String[] {"Acero", "Hierro"});

        persona1.sacarPasaporte("116650039", "Costarricense", "2020-05-30", "2030-05-30", true);
        persona1.tomarVuelo("España");

        persona2.sacarPasaporte("112233445", "Gringo", "2015-01-15", "2025-01-15", false);
        persona2.tomarVuelo("Costa Rica");

        persona1.adoptarMascota(mascota);
        persona1.jugar();

        persona2.adoptarMascota(mascota);
        persona2.jugar();

        persona1.soldarMetal("Hierro", soldadora);
        persona1.soldarMetal("Aluminio", soldadora);

    }
}
