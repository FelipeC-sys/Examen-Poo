public class ItemMenu {

    // Atributos//

    private String id;
    private String nombre;
    private double precio;

    // Constructor//

    public ItemMenu(String id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Get and Set//

    public String getId() {return id;}
    public String getNombre() {return nombre;}
    public double getPrecio() {return precio;}
    
    public void setNombre(String nombre) {this.nombre=nombre;}
    public void setPrecio(double precio) {this.precio=precio;}

    public String obtenerDetalles() 
    { return "id: " + id + " Nombre: " + nombre + " Precio: " + precio;}

}