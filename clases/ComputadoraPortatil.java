package clases;

public class ComputadoraPortatil extends ProductoElectrodomestico {

    //Atributos específicos para la computadora
    private String marca;
    private int memoriaRam;
    private String numeroDeSerie;

    //Constructor que inicializa los atributos heredados y los específicos
    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String marca, int memoriaRam, String numeroDeSerie){
        super(nombre, precio, cantidadDisponible);
        this.marca = marca;
        this.memoriaRam = memoriaRam;
        this.numeroDeSerie = numeroDeSerie;
    }
    //Getters y Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public String getNumeroDeSerie() {
        return numeroDeSerie;
    }

    public void setNumeroDeSerie(String numeroDeSerie) {
        this.numeroDeSerie = numeroDeSerie;
    }

    //Se sobreescribe el método para desplegar la información
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Tipo: Computadora Portatil");
        System.out.println("Marca: " + marca);
        System.out.println("Memoria RAM: " + memoriaRam + "GB");
        System.out.println("Numero de serie: " + numeroDeSerie);
    }
}