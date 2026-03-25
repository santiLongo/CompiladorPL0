
package compilador;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import static java.lang.Character.isDigit;
import static java.lang.Character.isLetter;
import static java.lang.Character.isLetterOrDigit;
import static java.lang.Character.isWhitespace;
import static java.lang.Integer.toHexString;


public class AnalizadorLexico {
    
    private FileReader codigo;
    private BufferedReader br;
    private char simb;
    private int contador;
    private String nomIdent;
    private String cadena;
    
    public AnalizadorLexico(File programa) throws FileNotFoundException, IOException {
        try{
            this.codigo = new FileReader(programa);
            this.br = new BufferedReader(codigo);
        }catch(IOException excepcion){
            excepcion.printStackTrace(System.out);
        }
        this.simb = (char) br.read();
        this.contador = 1;
        this.nomIdent = "";
        this.cadena = "'NUM'";
    }
    
    public String escanear() throws IOException{
        String palabra = "";
        String numero = "";
        
        do{
            if(simb == '\n'){
                contador++;
            }
            if(Character.toString(simb).equals("'")){
                do{
                    palabra = palabra + simb;
                    simb = (char) br.read();
                }while(!Character.toString(simb).equals("'") && simb != '\n' && simb != '￿');
                palabra = palabra + simb;
                if(Character.toString(simb).equals("'")){
                    cadena = palabra;
                    simb = (char) br.read();
                    palabra = "cadena";
                    EntradaSalida.mostrarString(palabra);
                    return palabra;
                }else{
                    simb = (char) br.read();
                    palabra = "NUL";
                    EntradaSalida.mostrarString(palabra);
                    return palabra;
                }
            }
            
            if(isDigit(simb) && palabra.isEmpty()){
                do{
                    numero = numero + simb;
                    simb = (char) br.read();
                }while(isDigit(simb) && !isWhitespace(simb));
                EntradaSalida.mostrarString(numero);
                return numero;
            }
            
            if(isLetter(simb)){
                do{
                    palabra = palabra + simb;
                    simb = (char) br.read();
                }while(isLetterOrDigit(simb) && !isWhitespace(simb));
                return palabraIdentOReservada(palabra);
            }
            
            if(!isLetterOrDigit(simb) && !isWhitespace(simb) && simb != '￿'){
                palabra = palabra + simb;
                if(simboloTerminado(palabra)){
                    simb = (char) br.read();
                    if(!isLetterOrDigit(simb) && !isWhitespace(simb) && simb != '￿'){
                        palabra = palabra + simb;
                    }else return simbolo(palabra);
                }
                simb = (char) br.read();
                return simbolo(palabra);
            }
            simb = (char) br.read();
        }while(simb != '￿');
        return "EOF";
    }
    
    public void cerrarAnalizador() throws IOException{
        codigo.close();
    }
    
    private boolean simboloTerminado(String simbolo){
        switch (simbolo){
            case ":":
                return true;
            case "<":
                return true;
            case ">":
                return true;
        }
        
        return false;
    }
    
    private String palabraIdentOReservada(String palabra){
        switch (palabra.toUpperCase()){
            case "CONST":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "VAR":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "PROCEDURE":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "CALL":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "BEGIN":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "END":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "IF":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "THEN":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "WHILE":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "DO":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "ODD":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "READLN":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "WRITELN":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            case "WRITE":
                EntradaSalida.mostrarString(palabra);
                return palabra.toUpperCase();
            default:
                EntradaSalida.mostrarString(palabra);
                nomIdent = palabra;
                return "ident";
        }
    }
    
    private String simbolo(String palabra){
        switch (palabra){
            case ":=":
                EntradaSalida.mostrarString(palabra);
                palabra = "Asignacion";
                return palabra;
            case ":":
                EntradaSalida.mostrarString(palabra);
                palabra = "NUL";
                return palabra;    
            case "<=":
                EntradaSalida.mostrarString(palabra);
                palabra = "Menor o igual";
                return palabra;
            case "<>":
                EntradaSalida.mostrarString(palabra);
                palabra = "Distinto";
                return palabra;
            case "<":
                EntradaSalida.mostrarString(palabra);
                palabra = "Menor";
                return palabra;
            case ">=":
                EntradaSalida.mostrarString(palabra);
                palabra = "Mayor o igual";
                return palabra;
            case ">":
                EntradaSalida.mostrarString(palabra);
                palabra = "Mayor";
                return palabra;
            case "=":
                EntradaSalida.mostrarString(palabra);
                palabra = "Igual";
                return palabra;
            case ";":
                EntradaSalida.mostrarString(palabra);
                palabra = "Punto y coma";
                return palabra;
            case ",":
                EntradaSalida.mostrarString(palabra);
                palabra = "Coma";
                return palabra;
            case "{":
                EntradaSalida.mostrarString(palabra);
                palabra = "Llave apertura";
                return palabra;
            case "}":
                EntradaSalida.mostrarString(palabra);
                palabra = "Llave cierre";
                return palabra;
            case "+":
                EntradaSalida.mostrarString(palabra);
                palabra = "Suma";
                return palabra;
            case "-":
                EntradaSalida.mostrarString(palabra);
                palabra = "Resta";
                return palabra;
            case "/":
                EntradaSalida.mostrarString(palabra);
                palabra = "Barra";
                return palabra;
            case ".":
                EntradaSalida.mostrarString(palabra);
                palabra = "Punto";
                return palabra;
            case "*":
                EntradaSalida.mostrarString(palabra);
                palabra = "Asterisco";
                return palabra;
            case "(":
                EntradaSalida.mostrarString(palabra);
                palabra = "Parentesis de apertura";
                return palabra;
            case ")":
                EntradaSalida.mostrarString(palabra);
                palabra = "Parentesis de cierre";
                return palabra;
            default:
                EntradaSalida.mostrarString(palabra);
                return palabra;
        }
    }
    
    public String recuperoIdent(){
        String nIdent = nomIdent;
        nomIdent = "";
        return nIdent;
    }
    
    public void cargarCadena(GeneradorDeCodigo gen){
        int i = 0; 
        while(i<cadena.length()){
            char carac = cadena.charAt(i);
            if(carac != '\''){
                gen.cargarByte(carac);
            }
        i++;
        }
        gen.cargarByte(0x00);
    }
    
    public int devolverLinea(){
        return this.contador;
    }
}

