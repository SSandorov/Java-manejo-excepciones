public class Main {
    public static void main(String[] args) {

        //* Las excepciones son eventos que ocurren durante la ejecucion de un 
        //* programa y que interrumpen el flujo normal del codigo
        //* Los errores son problemas mas graves que suceden al nivel del sistema
        //* o de la maquina virtual

        //* Las excepciones se pueden prevenir, los errores no
        //* Un ejemplo de error seria un bucle infinito que rompe el programa */

        //* Ejemplo de manejo de excepcion */
        try {
            int result = 10/0;
            System.out.println(result);
        //* catch() {} // Podemos emplear el numero de catches que necesitemos
        } catch (ArithmeticException e) {
            // System.out.println("Division por cero");
            //* Para debugear tenemos varias maneras de hacerlo
            //* 1. Stacktrace: pila de errores de ejecucion
            // e.printStackTrace();
            //* 2. Imprimir mensaje de excepcion
            // System.out.println("Error: " + e.getMessage());
            //* 3. Stacktrace element
            StackTraceElement[] stack = e.getStackTrace();
            for (StackTraceElement element: stack) {
                System.out.println("Clase: " + element.getClassName());
                System.out.println("Metodo: " + element.getMethodName());
                System.out.println("Archivo: " + element.getFileName());
                System.out.println("Linea: " + element.getLineNumber());
                System.out.println();
            }
        } finally {
            //* Se ejecuta siempre
            System.out.println("Este mensaje se ejecuta siempre");
        }

        //* Cuando una excepcion es manejada, el programa se sigue ejecutando sin problema */
        System.out.println("EL programa finaliza");
        
    }
}