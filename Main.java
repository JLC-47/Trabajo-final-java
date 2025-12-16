import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorProductos producto = new GestorProductos();
        

        

        boolean debeContinuar = true;
        System.out.println("Bienvenido al sistema  'Register' que te ayuda a administrar tus productos");

        // Aqui se crea el ciclo para que el usuario ingrese las opciones con las que desea interactuar
        while (debeContinuar) {
            System.out.println("\n------Ingrese una opción------\n");
            System.out.println("1. Registar productos de gramaje");
            System.out.println("2. Registar productos biodegradables");
            System.out.println("3. Listar productos");
            System.out.println("4. Buscar producto");
            System.out.println("5. Actualizar información de un producto");
            System.out.println("6. Eliminar producto");
            System.out.println("7. Salir del sistema");
            System.out.println("\n------------------------------\n");


            int opcion = sc.nextInt();
            //Con el switch empezamos a crear las opciones para que el usuario interactue
            switch (opcion) {
                case 1:

                    System.out.println("Ingrese el id del producto:");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.println("Ingrese el nombre del producto:");
                    String nombre = sc.nextLine();

                    System.out.println("Ingrese el precio del producto:");
                    double precio = sc.nextDouble();

                    System.out.println("Ingrese la cantidad de stock del producto:");
                    int cantidadEnStock = sc.nextInt();

                    System.out.println("Ingrese el peso del producto (Digite solo el número, se tomará como peso en 'Kg'):");
                    double peso = sc.nextDouble();

                    // Se guarda los atributos del objeto
                    Productos productoG = new productosGramaje(id, nombre, precio, cantidadEnStock, peso);
                    //Imprime el metodo sibreescrito en la clase hija
                    System.out.println(productoG.mostrarInformacion());
                    // Añadir el objeto al ArrayList
                    producto.añadirProducto(productoG);

                    break;

                case 2:
                    System.out.println("Ingrese el id del producto:");
                    int idB = sc.nextInt();

                    sc.nextLine();

                    System.out.println("Ingrese el nombre del producto:");
                    String nombreB = sc.nextLine();

                    System.out.println("Ingrese el precio del producto:");
                    double precioB = sc.nextDouble();

                    System.out.println("Ingrese la cantidad de stock del producto:");
                    int cantidadEnStockB = sc.nextInt();

                    sc.nextLine();

                    System.out.println("El producto es biodegradable (Si / No)?");
                    String valor = sc.nextLine();
                    boolean esAmigable = true;
                    // condicion para verificar que el producto sea biodegradable
                    if (valor.equalsIgnoreCase("NO")) {
                        esAmigable = false;
                    }
                    // Se guarda los atributos del objeto
                    Productos productoB = new productosBiodegradable(idB, nombreB, precioB, cantidadEnStockB, esAmigable);
                    //Imprime el metodo sibreescrito en la clase hija
                    System.out.println(productoB.mostrarInformacion());
                    // Añadir el objeto al ArrayList
                    producto.añadirProducto(productoB);

                    break;

                //Llamamos al metodo que necesitamos para la operación
                case 3:
                    producto.listarProducto();
                    break;
                    
                //Llamamos al metodo que necesitamos para la operación ademas pedimos el parametro que recibimos en el metodo
                case 4:
                    System.out.println("Ingrese el id del producto que quiere buscar");
                    int ids = sc.nextInt(); 
                    producto.buscarProducto(ids);
                    break;

                //Llamamos al metodo que necesitamos para la operación ademas pedimos los parametros que recibimos en el metodo   
                case 5:
                    System.out.println("Ingrese el id del producto que quiere Actualizar");
                    int iD = sc.nextInt();

                    System.out.println("Ingrese el nuevo id");
                    int idN = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Ingrese el nuevo nombre");
                    String nNombre = sc.nextLine();

                    System.out.println("Ingrese el nuevo precio");
                    double nPrecio = sc.nextDouble();

                    System.out.println("Ingrese la nueva cantidad en stock");
                    int nStock = sc.nextInt();

                    producto.actualizarProducto(iD, idN, nNombre, nPrecio, nStock);
                    break;

                //Llamamos al metodo que necesitamos para la operación ademas pedimos el parametros que recibimos en el metodo    
                case 6:
                    System.out.println("Ingrese el id del producto que quiere eliminar");
                    int idDelete = sc.nextInt(); 
                    producto.eliminarProducto(idDelete);
                    break;

                //Esta verificación nos permite salir y terminar el ciclo
                case 7:
                    debeContinuar = false;
                    System.out.println("Has salido con exito del sistema, vueve pronto :-)");
                    break;
                
                //Esta condición verifica que si el numero es diferente de 7 imprimira el mensaje y volvera al ciclo
                default:
                    if (opcion != 7) {
                        System.out.println("\nOpcion no valida, ingrese una de las opciones que aparece en pantalla");
                    }
                    break;
            }

        }

        sc.close();

    }
    
}
