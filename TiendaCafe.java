/**
 * Clase principal que simula una tienda de café colombiano
 */
public class TiendaCafe {
    public static void main(String[] args) {
        System.out.println("BIENVENIDO A LA TIENDA DE CAFÉ COLOMBIANO");
        System.out.println("===============================================\n");
        
        // Crear instancias de cafés de diferentes regiones de Colombia
        Cafe cafeNariño = new Cafe("Café de Nariño", "Nariño", 45000, 25.5f);
        Cafe cafeAntioquia = new Cafe("Café Antioqueño", "Antioquia", 38000, 18.0f);
        Cafe cafeHuila = new Cafe("Café del Huila", "Huila", 52000, 15.75f);
        
        // Mostrar información de cada café
        System.out.println("INVENTARIO INICIAL DE CAFÉS:");
        System.out.println("================================\n");
        
        cafeNariño.mostrarInformacion();
        cafeAntioquia.mostrarInformacion();
        cafeHuila.mostrarInformacion();
        
        // Calcular y mostrar precios totales
        System.out.println("PRECIOS TOTALES POR CAFÉ:");
        System.out.println("============================\n");
        
        System.out.println(cafeNariño.getNombre() + ": $" + 
                          String.format("%,.0f", cafeNariño.calcularPrecioTotal()) + " COP");
        System.out.println(cafeAntioquia.getNombre() + ": $" + 
                          String.format("%,.0f", cafeAntioquia.calcularPrecioTotal()) + " COP");
        System.out.println(cafeHuila.getNombre() + ": $" + 
                          String.format("%,.0f", cafeHuila.calcularPrecioTotal()) + " COP");
        
        // Actualizar cantidad de uno de los cafés
        System.out.println("\nACTUALIZANDO INVENTARIO:");
        System.out.println("==========================\n");
        
        cafeNariño.actualizarCantidad(20.0f);
        cafeNariño.mostrarInformacion();

                // Aplicar descuento (para demostrar el método de la rama mejoras)
        System.out.println("\nAPLICANDO DESCUENTO ESPECIAL:");
        System.out.println("===============================\n");
        
        cafeHuila.aplicarDescuento(15); // 15% de descuento
        cafeHuila.mostrarInformacion();
        
        // Calcular valor total del inventario
        System.out.println("\nRESUMEN FINAL DEL INVENTARIO:");
        System.out.println("===============================\n");
        
        double valorTotal = cafeNariño.calcularPrecioTotal() + 
                          cafeAntioquia.calcularPrecioTotal() + 
                          cafeHuila.calcularPrecioTotal();
        
        System.out.println("Valor total del inventario: $" + 
                          String.format("%,.0f", valorTotal) + " COP");
        System.out.println("\n¡Gracias por visitar nuestra tienda de café colombiano!");
    }
}