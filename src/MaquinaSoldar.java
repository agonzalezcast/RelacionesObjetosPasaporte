import java.util.Arrays;

public class MaquinaSoldar {
    private String marca;
    private String modelo;
    private String potencia;
    private String[] metalPermitido;

    public MaquinaSoldar(String marca, String modelo, String potencia, String[] metalPermitido) {
        this.marca = marca;
        this.modelo = modelo;
        this.potencia = potencia;
        this.metalPermitido = metalPermitido;
    }

    public void soldar(String metal){
        boolean permitido = false;
        for (int i=0; i < metalPermitido.length; i++) {
            if (metalPermitido[i].equals(metal)) {
                permitido = true;
                System.out.println("La máquina de soldar " + marca + " " + modelo + " solda el " + metal);
                break;
            }
        }
        if (!permitido){
            System.out.println("La máquina de soldar " + marca + " " + modelo + " no puede soldar " + metal);
        }
    }

}
