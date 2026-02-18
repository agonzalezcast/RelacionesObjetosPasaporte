public class Mascota {
    private String nombre;
    private String especie;
    private String edad;

    public Mascota(String nombre, String especie, String edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

}
