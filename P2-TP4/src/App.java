import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws Exception {
         seccion1();
         seccion2();
         seccion3();
         seccion4();
    }

     static void seccion1() {
        System.out.println("\"\\SECCIÓN 1\\n\"");
        System.out.println("Ejercicio 1.1 (Bloques try/catch y captura de información):");
        try { //try para capturar la excepcion
            int numero = Integer.parseInt("abc"); // esto falla y lanza la excepcion
            System.out.println(numero);
        } catch (NumberFormatException e) {
            System.out.println("Mensaje de error: " + e.getMessage()); // captura el mensaje de error
            System.out.println("Tipo de excepcion: " + e.getClass().getName());
        }


        System.out.println("Ejercicio 1.2 (El bloque finally)");
        try {
            int resultado = 10 / 0; // lanza exepcion de division por 0
            System.out.println("Resultado: " + resultado);
            
        } catch (ArithmeticException e){
            System.out.println("Error capturado: " + e.getLocalizedMessage());
        } finally {
            System.out.println("Limpia el final"); // esto se imprime siempre.
        }



        System.out.println("Ejercicio 1.3 (Uso de multi-catch)");
        String input = "abc";
        try{
            int numero = Integer.parseInt(input); 
            int resultado = 100/numero;
            System.out.println("Resultado: " + resultado);
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Error de calculo o conversacion: " + e.getMessage());
        }
        }


        static void seccion2() {

            System.out.println("\nSECCIÓN 2: Validación, Fail-Fast y Mensajes Claros\n");
            System.out.println("Ejercicio 2.1 (Validar entradas y Fallar Rápido / Fail-fast)");
            try {
                registrarUsuario(null, 25); // nombre nulo debe lanzar una exepcion
            } catch (IllegalArgumentException e){
                System.out.println("Error Capturado: " + e.getMessage());
            }

            try{
                registrarUsuario("Franco", -5); // edad negativa debe lanzar una exepcion
            } catch(IllegalArgumentException e){
                System.out.println("Error capturado: " + e.getMessage());
            }


            System.out.println("Ejercicio 2.2 (Uso de mensajes claros y captura específica)");
             try {
                    registrarUsuario("Quique", -10);
                    
                } catch (IllegalArgumentException e) {
                        System.out.println("Validación fallida: " + e.getMessage());
                    }

             try {
                    registrarUsuario("Pedro", 30);

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }

            static void registrarUsuario(String nombre, int edad) {
                if (nombre == null || nombre.isBlank()) {
                    throw new IllegalArgumentException("El nombre no puede ser nulo ni estar en blanco.");
                }
                if (edad < 0) {
                    throw new IllegalArgumentException("La edad no puede ser negativa.");
                }
                System.out.println("Usuario registrado: " + nombre + ", edad: " + edad);
            }


            static void seccion3() {
                System.out.println("\n SECCIÓN 3: Excepciones Personalizadas \n");
                System.out.println("Ejercicio 3.1 (Excepción Checked Personalizada)");
                CuentaBancaria cuenta = new CuentaBancaria(1000.0);
                try{
                    cuenta.retirar(1500.0); // falla poque 1500>1000
                    System.out.println("Retiro Exitoso!");
                 } catch (SaldoInsuficienteException e){
                    System.out.println("Operacion Rechazada: " + e.getMessage());
                 } finally {
                    System.out.println("Saldo Actual: " + cuenta.getSaldo());
                 }

                 // Retiro valido
                 try{
                    cuenta.retirar(200.0);
                    System.out.println("Retiro de $200 exitoso!. Saldo restante: " + cuenta.getSaldo());
            
                 } catch(SaldoInsuficienteException e){
                    System.out.println("Error: "+ e.getMessage());
                 }

                 System.out.println("\nEjercicio 3.2 (Excepción Unchecked Personalizada)");
                 try{
                    Producto p = new Producto("Laptop", - 500.0);

                 } catch (ProductoInvalidoException e){
                    System.out.println("Producto inválido: " + e.getMessage());
                 }

                 //Producto invalido
                 Producto p2 = new Producto("Mouse", 25.0);
                    System.out.println("Producto creado: " + p2.getNombre() + " - $" + p2.getPrecio());
                }


            static void seccion4() {
                System.out.println("\nSECCIÓN 4: try-with-resources \n");
                crearArchivoPersonas();
                System.out.println(" Ejercicio 4.1 (Manejo de archivos con try-with-resources)");
                System.out.println("Contenido de personas.txt:");

                try (BufferedReader br = new BufferedReader(new FileReader("personas.txt"))) {
                    String linea;
                    while ((linea = br.readLine()) != null) {
                        System.out.println("  → " + linea);
                    }
                } catch (IOException e) {
                         // IOException se lanza si el archivo no existe, no se puede leer, etc.
                        System.out.println("No se pudo procesar el archivo: " + e.getMessage());
                 }

                        System.out.println("\nArchivo procesado y cerrado automáticamente.");
   
   
                    }


                    static void crearArchivoPersonas() {
                        try (FileWriter fw = new FileWriter("personas.txt")) {
                            fw.write("→ Leylen\n");
                            fw.write("→ Juan\n");
                            fw.write("→ Quique\n");
                        } catch (IOException e) {
                           System.out.println("No se pudo crear el archivo: " + e.getMessage());
                        }
                    }
}
        

        

        
