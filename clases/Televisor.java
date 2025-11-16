package clases;

public class Televisor extends ProductoElectrodomestico{

    //Atributos específicos para televisor
    private int tamanoPantalla;
    private String resolucion;

    //Constructor que inicializa los atributos heredados y los específicos
    public Televisor(String nombre, double precio, int cantidadDisponible, int tamanoPantalla, String resolucion){
        super(nombre, precio, cantidadDisponible);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    //Getters y Setters
    public int getTamanoPantalla() {
        return tamanoPantalla;
    }

    public void setTamanoPantalla(int tamanoPantalla) {
        this.tamanoPantalla = tamanoPantalla;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    //Se sobreescribe el método para desplegar la información
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Tipo: Televisor");
        System.out.println("Tamano de Pantalla: " + tamanoPantalla + " pulgadas");
        System.out.println("Resolucion: " + resolucion);
    }
}
