import clases.ProductoElectrodomestico;
import clases.Televisor;
import clases.ComputadoraPortatil;
import clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args){
        //Se instancian los objetos
        TiendaElectronica tienda = new TiendaElectronica();
        Televisor tv1 = new Televisor("LG Led Smart Tv", 239.990, 5, 43, "HD");
        Televisor tv2 = new Televisor("Led Phillips Tv", 499.990, 0, 55, "UHD 4K");
        ComputadoraPortatil compu1 = new ComputadoraPortatil("Notebook Vivobook Go", 319.990, 1, "Asus", 8, "E1404GANK128W");
        ComputadoraPortatil compu2 = new ComputadoraPortatil("Yoga Slim 7i", 1108.317, 2, "Lenovo", 16, "LPDDR5X85MT");

        //Se agregan al inventario de tienda
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(compu1);
        tienda.agregarProducto(compu2);

        //Se muestran los productos de la tienda
        tienda.mostrarProductosInventario();

        //Se buscan productos en el inventario
        tienda.buscarProductoNombre("Dell XPS 13");
        tienda.buscarProductoNombre("LG Led Smart Tv");

        //Se realizan ventas
        System.out.println("------Ventas------");
        tienda.venta("LG Led Smart Tv");
        tienda.venta("Led Phillips Tv");
        tienda.venta("Notebook Vivobook Go");
        tienda.venta("Yoga Slim 7i");
        tienda.venta("Dell XPS 13");

        //Se muestra el inventario actualizado
        tienda.mostrarProductosInventario();
    }
}
