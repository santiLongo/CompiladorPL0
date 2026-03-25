package compilador;

import Core.ExtensionMethods.StringUtils;

import java.io.File;
import java.io.IOException;
import static java.lang.Integer.toHexString;
import java.util.ArrayList;

public class Compilador {
    
    public static void main(String[] args) throws IOException {
        if(args.length > 1){
            throw new IOException("No se pueden enviar mas de un argumento.");
        }

        String nombreArchivo;
        if(args.length == 0 || StringUtils.IsNullOrEmpty(args[0])){
            nombreArchivo = EntradaSalida.leerString("Nombre del programa:");
        } else {
            nombreArchivo = args[0];
        }

        File programa = new File(nombreArchivo);

        AnalizadorLexico analx = new AnalizadorLexico(programa);
        GeneradorDeCodigo gen = new GeneradorDeCodigo();
        AnalizadorSintactico anals = new AnalizadorSintactico(analx, gen);

        anals.programa();
        gen.volcarMemEnArch(nombreArchivo);
    }
    
}
