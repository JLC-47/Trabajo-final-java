import java.util.ArrayList;


public class GestorProductos {
    ArrayList<Productos> produc;
    
    public GestorProductos (){
        produc = new ArrayList<>();
    }

    public void añadirProducto(Productos productos){
        produc.add(productos);
    }
    //Metodo para listar los productos
    public void listarProducto(){
        System.out.println("\n Productos registrados:");
        //Esta condición verifica que el array no este vacio
        if (produc.isEmpty()) {
            System.out.println("No hay productos registrados");
        }else {
            for (Productos producto : produc) {
                System.out.println("Id: " + producto.getId() + " Nombre: " + producto.getNombre() +  " Precio: $ " + producto.getPrecio() + " Cantidad en stock: " +  producto.getCantidadEnStock());
                
            }

        }
    }

    //Metodo para buscar un producto atravez de su id
    public void buscarProducto(int id){
        for (Productos producto : produc) {
            //Comparamos que el id que se ingrese sea igual al id que este guaradato en el ArrayList (Esto a traves de una condición )
            if (producto.getId() == id) {
                System.out.println(producto.mostrarInformacion());
            }else {
                System.out.println("El id del producto no se encuentra registrado en el sistema");

            }
            
        }

    }

    //Metodo para actualizar un producto a traves del id
    public void actualizarProducto(int id, int idN, String nNombre, double nPrecio , int nStock){
        //Aqui recoremos el ArrayList
        for (Productos producto : produc) {
            //Verificamos con una condición el id que ingresa el usuario y lo comparamos con el id que se quiere actualizar y actualizamos los datos mas importantes 
            if (producto.getId() == id) {
                producto.setId(idN);
                producto.setNombre(nNombre);
                producto.setPrecio(nPrecio);
                producto.setCantidadEnStock(nStock);

                System.out.println("\n" + producto.mostrarInformacion());
            } else {
                System.out.println("El id del producto no se encuentra registrado en el sistema");
                
            }
            
        }

    }

    //Metodo para eliminar un producto a traves de su id
    public void eliminarProducto(int id){
        //Aqui recoremos el ArrayList
        for (Productos producto : produc) {
            //Verificamos con una condición el id que ingresa el usuario y lo comparamos con el id que se quiere eliminar y eliminamos el producto
            if (producto.getId() == id) {
                produc.remove(producto);
                System.out.println("Producto eliminado con exito");
            } else {
                System.out.println("No se ha encontrado el id para eliminar, intente nuevamente");
            }
            
        }
    }

}
