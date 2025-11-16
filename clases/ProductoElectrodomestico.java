package clases;

public class ProductoElectrodomestico {
    
    //Atributos
    private String nombre;
    private double precio;
    private int cantidadDisponible;

    //Constructor que inicializa los tres atributos
    public ProductoElectrodomestico(String nombre, double precio, int cantidadDisponible){
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    //Constructor sobrecargado que inicializa nombre y precio
    public ProductoElectrodomestico(String nombre, double precio){
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = 0;
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    // Método para mostrar información del producto
    public void mostrarInformacion(){
        System.out.println("Informacion del producto:");
        System.out.println("Nombre del producto: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad disponible: " + cantidadDisponible);
    }
}
