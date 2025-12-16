public class productosGramaje  extends Productos{
    private double peso;

    public productosGramaje (int id, String nombre, double precio, int cantidadEnStock, double peso){
        super(id, nombre, precio, cantidadEnStock);
        this.peso = peso;
    }
    
    @Override
    // Metodo sobre escrito de la clase padre, y se verifica con una condición el atributo propio de la clase hija
    public String mostrarInformacion() {
        String resultado;
        if (peso >= 25) {
            resultado ="El producto " + getNombre() + " es un producto pesdado y sus detalles son: \n" + super.mostrarInformacion() + " y su peso es: " + peso + "Kg.";
        }else{
            resultado = "Es un producto liviano y sus detalles son: \n" + super.mostrarInformacion() + " y su peso es: " + peso + "Kg.";

        }

        return resultado;
    }

    public double getPeso() {
        return peso;
    }
}
