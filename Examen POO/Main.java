public class Main {
    public static void main(String[] args) {

        GestorPedidos gestor = new GestorPedidos();

        // Datos//

        PlatoComida p1 = new PlatoComida("P01", "Hamburguesa", 15000, false);
        PlatoComida p2 = new PlatoComida("P02", "Ensalada", 12000, true);

        Bebida b1 = new Bebida("B01", "Coca Cola", 5000, 350);
        Bebida b2 = new Bebida("B02", "Jugo de Naranja", 6000, 400);

        gestor.agregarItem(p1);
        gestor.agregarItem(p2);
        gestor.agregarItem(b1);
        gestor.agregarItem(b2);

        double total = 0;

        System.out.println("Pedido final");

        for (ItemMenu item : gestor.getItems()) {
            System.out.println(item.obtenerDetalles());
            total += item.getPrecio();
        }

        System.out.println("TOTAL A PAGAR: " + total);
    }
}
