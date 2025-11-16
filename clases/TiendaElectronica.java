package clases;

import java.util.ArrayList;

public class TiendaElectronica {
    //Atributos
    private ArrayList<ProductoElectrodomestico> listaDeProductos = new ArrayList<>();
    
    //Método para agregar productos al inventario
    public void agregarProducto(ProductoElectrodomestico producto){
        listaDeProductos.add(producto);
    }

    //Método para mostrar todos los productos disponibles
    public void mostrarProductosInventario(){
        if(listaDeProductos.isEmpty()){
            System.out.println("Inventario vacio");
        }else{
            System.out.println("Inventario:\n");
            
            for(ProductoElectrodomestico producto : listaDeProductos){
                producto.mostrarInformacion();
                System.out.println("----------------------------------");
            }
        }
    }
    
    //Método para buscar un producto por su nombre
    public ProductoElectrodomestico buscarProductoNombre(String nombre){
        for(ProductoElectrodomestico producto : listaDeProductos){
            if (producto.getNombre().equalsIgnoreCase(nombre)){
                return producto;
            }
        }
        System.out.println("Producto no encontrado.");
        return null;
    }

    //Método de ventas
    public void venta(String nombreProducto){
        ProductoElectrodomestico producto = buscarProductoNombre(nombreProducto);

        if(producto!=null){
            int cantidad = producto.getCantidadDisponible();
            if (cantidad > 0) {
                producto.setCantidadDisponible(cantidad-1);
                System.out.println("Venta realizada con exito, nueva disponibilidad de producto: " + producto.getCantidadDisponible());
            }else{
                System.out.println("Producto agotado");
            }
        }
    }
}
