public class productosBiodegradable extends Productos {
    private boolean esBiodegradable;

    public productosBiodegradable(int id, String nombre, double precio, int cantidadEnStock, boolean esBiodegradable){
        super(id, nombre, precio, cantidadEnStock);
        this.esBiodegradable = esBiodegradable;
    }


    @Override

    // Metodo sobre escrito de la clase padre, y se verifica con una condición el atributo propio de la clase hija
    public String mostrarInformacion() {
        String resultado;
        if (esBiodegradable) {
            resultado = super.mostrarInformacion() + " este producto es amigable con el medio ambiente";
        }else {
            resultado = super.mostrarInformacion() + " este producto puede contaminar el medio ambiente";

        }
        return resultado;

    }

    public boolean isEsBiodegradable() {
        return esBiodegradable;
    }
    public void setEsBiodegradable(boolean esBiodegradable) {
        this.esBiodegradable = esBiodegradable;
    }
}
