
package compilador;


public class MensajeDeError {
    public static void mostrar(int i, int contador) {
        switch (i){
            case 1:
                System.out.println("Se esperaba un punto. Linea " + contador);
                System.exit(1);
            case 2:
                System.out.println("Se esperaba un ident. Linea " + contador);
                System.exit(1);
            case 3:
                System.out.println("Se esperaba un numero. Linea " + contador);
                System.exit(1);
            case 4:
                System.out.println("Se esperaba un igual. Linea " + contador);
                System.exit(1);
            case 5:
                System.out.println("Se esperaba un punto y coma. Linea " + contador);
                System.exit(1);
            case 6:
                System.out.println("Se esperaba una asignacion. Linea " + contador);
                System.exit(1);
            case 7:
                System.out.println("Se esperaba un END. Linea " + contador);
                System.exit(1);
            case 8:
                System.out.println("Se esperaba un THEN. Linea " + contador);
                System.exit(1);
            case 9:
                System.out.println("Se esperaba un DO. Linea " + contador);
                System.exit(1);
            case 10:
                System.out.println("Se esperaba un operando. Linea " + contador);
                System.exit(1);
            case 11:
                System.out.println("Se esperaba una llave de cierre. Linea " + contador);
                System.exit(1);
            case 12:
                System.out.println("Se esperaba un parentesis de apertura. Linea " + contador);
                System.exit(1);
            case 13:
                System.out.println("Se esperaba un parentesis de cierre. Linea " + contador);
                System.exit(1);
            case 14:
                System.out.println("Se esperaba un PROCEDURE. Linea " + contador);
                System.exit(1);
            case 15:
                System.out.println("Quedan fuciones despues del cierre del programa. Linea " + contador);
                System.exit(1);
            case 16:
                System.out.println("Ident repetido. Linea " + contador);
                System.exit(1);
            case 17:
                System.out.println("No se encuentra ese ident. Linea " + contador);
                System.exit(1);
            case 18:
                System.out.println("Se esperaba un PROCEDURE. Linea " + contador);
                System.exit(1);
            case 19:
                System.out.println("Se esperaba una VAR. Linea " + contador);
                System.exit(1);
            case 20:
                System.out.println("Se esperaba una VAR o una CONST. Linea " + contador);
                System.exit(1);    
        }
    }
}
