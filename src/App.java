import java.util.Scanner;

public class App {
    
    static Scanner sc = new Scanner(System.in);
    static int numero;

    public static void main(String[] args) throws Exception {
        String respuesta = "si";
        boolean sw = true;
        while(respuesta.equals("si")){
            double productos[] = new double[cantidadProductos()];
            mostrarResultados(productos);
            sw = true;
            while(sw==true){
                System.out.print("\nDesea ingresar otro dia de ventas (si o no): ");
                respuesta = sc.nextLine();
                if(respuesta.equals("si") || respuesta.equals("no")){
                    sw = false;
                }
            }
        }
    }

    public static void mostrarResultados(double productos[]) {
        registrarProductos(productos);
        System.out.println("\n---- RESUMEN DE VENTAS ----\n");
        System.out.printf("Total vendido: $ %.0f%n", totalVentas(productos));
        System.out.printf("Precio promedio: $ %.0f%n", calcularPromedio(productos));
        System.out.printf("Producto mas caro: $ %.0f%n", obtenerPrecioMayor(productos));
        System.out.println("El numero del producto mas caro es: " + (numero + 1));
        System.out.printf("Producto mas barato: $ %.0f%n", obtenerPrecioMenor(productos));
        System.out.println("El numero del producto mas barato es: " + (numero + 1));
    }

    public static int cantidadProductos() {
        System.out.print("\nCuantos productos vendieron: ");
        int cantidad = sc.nextInt();
        sc.nextLine();
        return cantidad;
    }

    public static void registrarProductos(double productos[]) {
        boolean sw;
        for (int i=0; i<productos.length;i++){
            sw = false;
            while(sw==false){
                System.out.print("Ingrese precio del producto "+ (i+1) +": ");
                productos[i]=sc.nextDouble();
                if(productos[i]>0){
                    sw=true;
                }else{
                    System.out.println("Numero invalido intente de nuevo");
                }
            }
        }
        sc.nextLine();
    }

    public static double totalVentas(double productos[]) {
        double total = 0 ;
        for (int i=0; i<productos.length; i++){
            total += productos[i];
        }
        return total;
    }

    public static double calcularPromedio(double productos[]) {
        return totalVentas(productos)/productos.length;
    }

    public static double obtenerPrecioMayor(double productos[]) {
        double mayor = productos[0];
        numero = 0;
        for (int i=0; i<productos.length; i++){
            if(mayor<productos[i]){
                mayor = productos[i];
                numero = i;
            } 
        }
        return mayor;
    }

    public static double obtenerPrecioMenor(double productos[]) {
        double menor = productos[0] ;
        numero = 0;
        for (int i=0; i<productos.length; i++){
            if(menor>productos[i]){
                menor = productos[i];
                numero = i;
            } 
        }
        return menor;
    }
}
