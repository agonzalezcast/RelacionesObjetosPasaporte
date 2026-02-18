public class Persona {

    private String nombre;
    private String apellidos;
    private Pasaporte pasaporte;
    private Mascota mascota;


    public Persona(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public void sacarPasaporte(String numero, String nacionalidad, String fechaEmision, String fechaVencimiento, boolean estaVigente){
        pasaporte = new Pasaporte(numero, nacionalidad, fechaEmision, fechaVencimiento, estaVigente);
    }

    public void tomarVuelo(String destino){
        if (pasaporte == null){
            System.out.println(nombre + " " + apellidos + " no ha sacado el pasaporte.");
        }else if(pasaporte.getEstaVigente()){
            System.out.println(nombre + " " + apellidos + " toma un vuelo a " + destino + ".");
        }else{
            System.out.println(nombre + " " + apellidos + " no puede tomar el vuelo a " + destino + ", ya que su pasaporte no está vigente.");
        }
    }

    public void adoptarMascota(Mascota mascota){
        this.mascota = mascota;
    }

    public void jugar(){
        if (mascota == null){
            System.out.println(nombre + " " + apellidos + " no ha adoptado una mascota.");
        }else{
            System.out.println(nombre + " " + apellidos + " juega con " + mascota.getNombre() + ", su " + mascota.getEspecie());
        }
    }

    public void soldarMetal(String metal, MaquinaSoldar soldadora){
        soldadora.soldar(metal);
    }


}
