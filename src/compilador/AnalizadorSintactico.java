
package compilador;

import java.io.IOException;
import static java.lang.Character.isDigit;
import static java.lang.Character.isLetter;
import java.util.ArrayList;

public class AnalizadorSintactico {
    
        private AnalizadorLexico analx;
        private String codigo;
        private AnalizadorSemantico analsm;//**********************
        private GeneradorDeCodigo gen;
        private int contVar; 
    
    public AnalizadorSintactico(AnalizadorLexico analx, GeneradorDeCodigo gen){
        this.analx = analx;
        this.codigo = "";
        this.analsm = new AnalizadorSemantico(analx);//**********************
        this.gen = gen;
        this.contVar = 0;
    }
    
    public void programa() throws IOException{
        gen.cargarByte(0xBF);
        gen.cargarInt(0000);
        int posicion = gen.longitud();
        codigo = analx.escanear();
        bloque(0);
        if(codigo.equals("Punto")){
            codigo = analx.escanear();
        }else{
            MensajeDeError.mostrar(1,analx.devolverLinea());
        }
        codigo = analx.escanear();
        if(codigo.equals("EOF")){
            EntradaSalida.mostrarString("Ejecucion finalizada.");
            gen.cargarByte(0xE9);
            gen.cargarInt(1416 - (gen.longitud() + 4));
            gen.cargarIntEn((gen.leerIntEn(204)+gen.leerIntEn(212)+gen.longitud())-gen.leerIntEn(244), posicion-4);//PONIENDO LA POSICION DE LAS VARIABLES. ANOTACION PREGUNTAR SI TENGO QUE PASAR LA POSICION ABSOLUTA DEL LAS VARIABLES O CON EL .SIZE //PREGUNTAR SI ESTA BIEN
            for(int i = 0; i<contVar; i++){//AGREGA 0000 POR CADA VARIABLE 
                gen.cargarInt(0000);
            }
            EntradaSalida.mostrarString("Cantidad de variables: " +contVar);
            gen.cargarIntEn(gen.longitud()-gen.leerIntEn(244), 416);//CARGANDO EN EL VirtualSize EL TAMAÑO DEL TEXT HASTA EL MOMENTO
            while((gen.longitud()%gen.leerIntEn(220) != 0)){//RELLENAR DE 0 HASTA QUE EL TAMAÑO DEL ARCHIVO SEA MULTIPLO DEL NUMERO EN 00DC
                gen.cargarByte(0x00);
            }
            gen.cargarIntEn(gen.longitud()-gen.leerIntEn(244), 188);//CARGANDO EL SizeOfCodeSection CON EL TAMAÑO DEL TEXT 
            gen.cargarIntEn(gen.longitud()-gen.leerIntEn(244), 424);//CARGANDO EL SizeOfRawData CON EL TAMAÑO DEL TEXT
            int sizeOfImage = (2 + (gen.leerIntEn(188) / gen.leerIntEn(216))) * gen.leerIntEn(216);//(2 + sizeOfCodeSection / sectionAlignment) * sectionAlignment
            gen.cargarIntEn(sizeOfImage,240);//CARGAR EL SizeOfImage y BaseOfData PARA FINALIZAR
            int baseOfData = (2 + (gen.leerIntEn(424) / gen.leerIntEn(216))) * gen.leerIntEn(216);
            gen.cargarIntEn(baseOfData,208);//CARGAR EL SizeOfImage y BaseOfData PARA FINALIZAR
            analx.cerrarAnalizador();
        }else MensajeDeError.mostrar(15,analx.devolverLinea());
    }
    
    private void bloque(int base) throws IOException{
        int desplazamiento = 0;
        gen.cargarByte(0xE9);//JMP hacia desues del bloque //YA ESTA BIEN, POR EL SALTO QUE ESTA DESPUES DE LA POSICION QUE LE PONGO AL PROCEDURE
        gen.cargarInt(0000);
        int posicion = gen.longitud();
        if(codigo.equals("CONST")){
            Ident ident = new Ident();//**********************
            ident.setIdentificador(codigo);//**********************
            codigo = analx.escanear();
            if(codigo.equals("ident")){
                ident.setNombre(analx.recuperoIdent());//**********************
                codigo = analx.escanear();
            }else MensajeDeError.mostrar(2,analx.devolverLinea());
            if(codigo.equals("Igual")){
                codigo = analx.escanear();
            }else MensajeDeError.mostrar(4,analx.devolverLinea());
            try {
               Integer.parseInt(codigo);
               ident.setValorIdent(Integer.parseInt(codigo));//**********************
               analsm.cargaIdent(base, (base + desplazamiento - 1), ident);//**********************
               desplazamiento = desplazamiento + 1;//**********************
               codigo = analx.escanear();
            } catch (NumberFormatException excepcion) {
                MensajeDeError.mostrar(3,analx.devolverLinea());
            }
            while(codigo.equals("Coma")){
                Ident identDos = new Ident();
                identDos.setIdentificador(ident.getIdentificador());//**********************
                codigo = analx.escanear();
                if(codigo.equals("ident")){
                    identDos.setNombre(analx.recuperoIdent());//**********************
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(2,analx.devolverLinea());
                if(codigo.equals("Igual")){
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(4,analx.devolverLinea());
                try {
                   Integer.parseInt(codigo);
                   identDos.setValorIdent(Integer.parseInt(codigo));//**********************
                   analsm.cargaIdent(base, (base + desplazamiento - 1), identDos);//**********************
                   desplazamiento = desplazamiento + 1;//**********************
                   codigo = analx.escanear();
                } catch (NumberFormatException excepcion) {
                    MensajeDeError.mostrar(3,analx.devolverLinea());
                }
            }
            if(codigo.equals("Punto y coma")){
                codigo = analx.escanear();
            }else MensajeDeError.mostrar(5,analx.devolverLinea());
        }  
        
        if(codigo.equals("VAR")){
            Ident ident = new Ident();//**********************
            ident.setIdentificador(codigo);//**********************
            codigo = analx.escanear();
            if(codigo.equals("ident")){
                ident.setNombre(analx.recuperoIdent());//**********************
                int valorIdent = contVar * 4;
                ident.setValorIdent(valorIdent);
                contVar++;
                analsm.cargaIdent(base, (base + desplazamiento - 1), ident);//**********************
                desplazamiento = desplazamiento + 1;//**********************
                codigo = analx.escanear();
            }else MensajeDeError.mostrar(2,analx.devolverLinea());
            while(codigo.equals("Coma")){
                Ident identDos = new Ident();
                identDos.setIdentificador(ident.getIdentificador());//**********************
                codigo = analx.escanear();
                if(codigo.equals("ident")){
                    identDos.setNombre(analx.recuperoIdent());//**********************
                    int valorIdent = contVar * 4;
                    identDos.setValorIdent(valorIdent);
                    contVar++;
                    analsm.cargaIdent(base, (base + desplazamiento - 1), identDos);//**********************
                    desplazamiento = desplazamiento + 1;//**********************
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(2,analx.devolverLinea());
            }
            if(codigo.equals("Punto y coma")){
                codigo = analx.escanear();
            }else MensajeDeError.mostrar(5,analx.devolverLinea());
        }
        
        while(codigo.equals("PROCEDURE")){
            Ident ident = new Ident();//**********************
            ident.setIdentificador(codigo);//**********************
            codigo = analx.escanear();
            if(codigo.equals("ident")){
                ident.setNombre(analx.recuperoIdent());//**********************
                ident.setValorIdent(gen.longitud());//YA ESTA BIEN, ESTA POSICION
                analsm.cargaIdent(base, (base + desplazamiento - 1), ident);//**********************
                desplazamiento = desplazamiento + 1;//**********************
                codigo = analx.escanear();
            }else MensajeDeError.mostrar(2,analx.devolverLinea());
            if(codigo.equals("Punto y coma")){
                codigo = analx.escanear();
            }else MensajeDeError.mostrar(5,analx.devolverLinea());
            bloque(base + desplazamiento);
            gen.cargarByte(0xC3);//RET
            if(codigo.equals("Punto y coma")){
                codigo = analx.escanear();
            }else MensajeDeError.mostrar(5,analx.devolverLinea());
        }
        gen.cargarIntEn(gen.longitud() - posicion, posicion - 4);//Le cargo la posicion a la que tiene que saltar el JMP
        proposicion(base + desplazamiento - 1);
    }
    
    private void proposicion(int tope) throws IOException{
        int posicion = 0;
        switch (codigo){
            case "ident":
                Ident ident = analsm.buscarIdent(analx.recuperoIdent(), tope);//**********************
                codigo = analx.escanear();
                if(codigo.equals("Asignacion")){
                    analsm.verificarIdent(codigo, ident);//**********************
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(6,analx.devolverLinea());
                expresion(tope);
                gen.cargarByte(0x58);//POP EAX
                gen.cargarByte(0x89);//MOV [EDI+abcdefgh], EAX
                gen.cargarByte(0x87);
                gen.cargarInt(ident.getValorIdent());//SI ESTA BIEN
                break;
            case "CALL":
                codigo = analx.escanear();
                if(codigo.equals("ident")){
                    ident = analsm.buscarIdent(analx.recuperoIdent(), tope);//**********************
                    analsm.verificarIdent("CALL", ident);//**********************
                    gen.cargarByte(0xE8);//CALL DESPLAZAMIENTO->(POSCION PROCEDURE - (POSICION ACTUAL + 4))
                    gen.cargarInt(ident.getValorIdent() - (gen.longitud() + 4));//YA ESTA BIEN
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(2,analx.devolverLinea());
                break;
            case "BEGIN":
                codigo = analx.escanear();
                proposicion(tope);
                while(codigo.equals("Punto y coma")){
                    codigo = analx.escanear();
                    proposicion(tope);
                }
                if(codigo.equals("END")){
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(7,analx.devolverLinea());
                break;
            case "IF":
                codigo = analx.escanear();
                condicion(tope);
                posicion = gen.longitud();
                if(codigo.equals("THEN")){
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(8,analx.devolverLinea());
                proposicion(tope);
                gen.cargarIntEn((gen.longitud()-posicion), posicion - 4);//YA ESTA BIEN
                break;
            case "WHILE":
                codigo = analx.escanear();
                int posicionCondicion = gen.longitud();
                condicion(tope);
                posicion = gen.longitud();//GUARDO LA POSICION PARA CAMBIAR EL SALTO MAS ADELANTE //YA ESTA BIEN
                if(codigo.equals("DO")){
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(9,analx.devolverLinea());
                proposicion(tope);
                gen.cargarByte(0xE9);//JMP HACIA ATRAS PARA VOLVER A EVALUAR LA CONDICION
                gen.cargarInt(posicionCondicion - (gen.longitud() + 4));//CREO QUE ESTA BIEN
                gen.cargarIntEn((gen.longitud()-posicion), posicion - 4);//CAMBIO LA POSICION DEL SALTO
                break;
            case "READLN":
                codigo = analx.escanear();
                if(codigo.equals("Parentesis de apertura")){
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(12,analx.devolverLinea());
                if(codigo.equals("ident")){
                    ident = analsm.buscarIdent(analx.recuperoIdent(), tope);//**********************
                    analsm.verificarIdent("READLN", ident);//**********************
                    gen.cargarByte(0xE8);
                    gen.cargarInt(1424 - (gen.longitud() + 4));//RUTINA E/S PARA LEER NUMEROS ENTEROS POR CONSOLA
                    gen.cargarByte(0x89);//MOV [EDI+abcdefgh], EAX
                    gen.cargarByte(0x87);
                    gen.cargarInt(ident.getValorIdent());//SI ESTA BIEN
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(2,analx.devolverLinea());    
                while(codigo.equals("Coma")){
                    codigo = analx.escanear();
                    if(codigo.equals("ident")){
                        ident = analsm.buscarIdent(analx.recuperoIdent(), tope);//**********************
                        analsm.verificarIdent("READLN", ident);//**********************
                        gen.cargarByte(0xE8);
                        gen.cargarInt(1424 - (gen.longitud() + 4));//RUTINA E/S PARA LEER NUMEROS ENTEROS POR CONSOLA
                        gen.cargarByte(0x89);//MOV [EDI+abcdefgh], EAX
                        gen.cargarByte(0x87);
                        gen.cargarInt(ident.getValorIdent());//SI ESTA BIEN
                        codigo = analx.escanear();
                    }else MensajeDeError.mostrar(2,analx.devolverLinea());
                }
                if(codigo.equals("Parentesis de cierre")){
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(13,analx.devolverLinea());
                
                break;
            case "WRITELN":
                codigo = analx.escanear();
                if(codigo.equals("Parentesis de apertura")){
                    codigo = analx.escanear();
                    if(codigo.equals("cadena")){
                        gen.cargarByte(0xB8);//MOSTRAR CADENA POR CONSOLA
                        gen.cargarInt(((gen.leerIntEn(204)+gen.leerIntEn(212)+gen.longitud())-gen.leerIntEn(244)) + 14);
                        gen.cargarByte(0xE8);
                        gen.cargarInt(992 - (gen.longitud() + 4));
                        gen.cargarByte(0xE9);
                        gen.cargarInt(0000);
                        int posicionCadena = gen.longitud();
                        analx.cargarCadena(gen);//CARGAR LOS CARACTERES DE LA CADENA
                        gen.cargarIntEn(gen.longitud() - posicionCadena, posicionCadena - 4);
                        codigo = analx.escanear();
                    }else {
                        expresion(tope);
                        gen.cargarByte(0x58);//MOSTRAR NUMERO ENTERO POR CONSOLA
                        gen.cargarByte(0xE8);
                        gen.cargarInt(1056 - (gen.longitud() + 4));
                    }
                    while(codigo.equals("Coma")){
                        codigo = analx.escanear();
                        if(codigo.equals("cadena")){
                            gen.cargarByte(0xB8);//MOSTRAR CADENA POR CONSOLA
                            gen.cargarInt(((gen.leerIntEn(204)+gen.leerIntEn(212)+gen.longitud())-gen.leerIntEn(244)) + 14);
                            gen.cargarByte(0xE8);
                            gen.cargarInt(992 - (gen.longitud() + 4));
                            gen.cargarByte(0xE9);
                            gen.cargarInt(0000);
                            int posicionCadena = gen.longitud();
                            analx.cargarCadena(gen);//CARGAR LOS CARACTERES DE LA CADENA
                            gen.cargarIntEn(gen.longitud() - posicionCadena, posicionCadena - 4);
                            codigo = analx.escanear();
                        }else {
                            expresion(tope);
                            gen.cargarByte(0x58);//MOSTRAR NUMERO ENTERO POR CONSOLA
                            gen.cargarByte(0xE8);
                            gen.cargarInt(1056 - (gen.longitud() + 4));
                        }
                    }
                    if(codigo.equals("Parentesis de cierre")){
                        codigo = analx.escanear();
                    }else MensajeDeError.mostrar(13,analx.devolverLinea());
                }
                gen.cargarByte(0xE8);//SALTO DE LINEA PARA LN
                gen.cargarInt(1040 - gen.longitud() - 4);
                break;
            case "WRITE":
                codigo = analx.escanear();
                if(codigo.equals("Parentesis de apertura")){
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(12,analx.devolverLinea());
                if(codigo.equals("cadena")){
                    gen.cargarByte(0xB8);//MOSTRAR CADENA POR CONSOLA
                    gen.cargarInt(((gen.leerIntEn(204)+gen.leerIntEn(212)+gen.longitud())-gen.leerIntEn(244)) + 14);
                    gen.cargarByte(0xE8);
                    gen.cargarInt(992 - (gen.longitud() + 4));
                    gen.cargarByte(0xE9);
                    gen.cargarInt(0000);
                    int posicionCadena = gen.longitud();
                    analx.cargarCadena(gen);//CARGAR LOS CARACTERES DE LA CADENA
                    gen.cargarIntEn(gen.longitud() - posicionCadena, posicionCadena - 4);
                    codigo = analx.escanear();
                }else {
                    expresion(tope);
                    gen.cargarByte(0x58);//MOSTRAR NUMERO ENTERO POR CONSOLA
                    gen.cargarByte(0xE8);
                    gen.cargarInt(1056 - (gen.longitud() + 4));
                }
                while(codigo.equals("Coma")){
                    codigo = analx.escanear();
                    if(codigo.equals("cadena")){
                        gen.cargarByte(0xB8);//MOSTRAR CADENA POR CONSOLA
                        gen.cargarInt(((gen.leerIntEn(204)+gen.leerIntEn(212)+gen.longitud())-gen.leerIntEn(244)) + 14);
                        gen.cargarByte(0xE8);
                        gen.cargarInt(992 - (gen.longitud() + 4));
                        gen.cargarByte(0xE9);
                        gen.cargarInt(0000);
                        int posicionCadena = gen.longitud();
                        analx.cargarCadena(gen);//CARGAR LOS CARACTERES DE LA CADENA
                        gen.cargarIntEn(gen.longitud() - posicionCadena, posicionCadena - 4);
                        codigo = analx.escanear();
                    }else {
                        expresion(tope);
                        gen.cargarByte(0x58);//MOSTRAR NUMERO ENTERO POR CONSOLA
                        gen.cargarByte(0xE8);
                        gen.cargarInt(1056 - (gen.longitud() + 4));
                    }
                }
                if(codigo.equals("Parentesis de cierre")){
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(13,analx.devolverLinea());
                break;
        }
    }
    
    private void condicion(int tope) throws IOException{
        if(codigo.equals("ODD")){
            codigo = analx.escanear();
            expresion(tope);
            gen.cargarByte(0x58);
            gen.cargarByte(0xA8);
            gen.cargarByte(0x01);
            gen.cargarByte(0x7B);
            gen.cargarByte(0x05);
            gen.cargarByte(0xE9);
            gen.cargarInt(0000);
        }else{
            expresion(tope);
            String operacion = "";
            switch (codigo){
                case "Igual":
                    operacion = codigo;
                    codigo = analx.escanear();
                    break;
                case "Distinto":
                    operacion = codigo;
                    codigo = analx.escanear();
                    break;
                case "Menor":
                    operacion = codigo;
                    codigo = analx.escanear();
                    break;
                case "Mayor":
                    operacion = codigo;
                    codigo = analx.escanear();
                    break;
                case "Mayor o igual":
                    operacion = codigo;
                    codigo = analx.escanear();
                    break;
                case "Menor o igual":
                    operacion = codigo;
                    codigo = analx.escanear();
                    break;
                default:
                    MensajeDeError.mostrar(10,analx.devolverLinea());
            }
            expresion(tope);
            gen.cargarByte(0x58);
            gen.cargarByte(0x5B);
            gen.cargarByte(0x39);
            gen.cargarByte(0xC3);
            switch (operacion){
                case "Igual":
                    gen.cargarByte(0x74);
                    gen.cargarByte(0x05);
                    break;
                case "Distinto":
                    gen.cargarByte(0x75);
                    gen.cargarByte(0x05);
                    break;
                case "Menor":
                    gen.cargarByte(0x7C);
                    gen.cargarByte(0x05);
                    break;
                case "Mayor":
                    gen.cargarByte(0x7F);
                    gen.cargarByte(0x05);
                    break;
                case "Mayor o igual":
                    gen.cargarByte(0x7D);
                    gen.cargarByte(0x05);
                    break;
                case "Menor o igual":
                    gen.cargarByte(0x7E);
                    gen.cargarByte(0x05);
                    break;
            }
            gen.cargarByte(0xE9);
            gen.cargarInt(0000);
        }
    }
    
    private void expresion(int tope) throws IOException{
        String operacion = "";
        switch (codigo){
            case "Suma":
                codigo = analx.escanear();
                break;
            case "Resta":
                operacion = codigo;
                codigo = analx.escanear();
                break;
        }
        termino(tope);
        if(operacion.equals("Resta")){
            gen.cargarByte(0x58);
            gen.cargarByte(0xF7);
            gen.cargarByte(0xD8);
            gen.cargarByte(0x50);
        }
        while(codigo.equals("Suma") || codigo.equals("Resta")){
            operacion = codigo;
            codigo = analx.escanear();
            termino(tope);
            if(operacion.equals("Suma")){
                gen.cargarByte(0x58);
                gen.cargarByte(0x5B);
                gen.cargarByte(0x01);
                gen.cargarByte(0xD8);
                gen.cargarByte(0x50);
            }else{
                gen.cargarByte(0x58);
                gen.cargarByte(0x5B);
                gen.cargarByte(0x93);
                gen.cargarByte(0x29);
                gen.cargarByte(0xD8);
                gen.cargarByte(0x50);
            }
        }
    }
    
    private void termino(int tope) throws IOException{
        factor(tope);
        while(codigo.equals("Barra") || codigo.equals("Asterisco")){
            String operacion = codigo;//Hay que guardar el tipo de operacion tengo que hacer
            codigo = analx.escanear();
            factor(tope);
            if(operacion.equals("Asterisco")){//opero lo que tengo en la pila
                gen.cargarByte(0x58);
                gen.cargarByte(0x5B);
                gen.cargarByte(0xF7);
                gen.cargarByte(0xEB);
                gen.cargarByte(0x50);
            }else{
                gen.cargarByte(0x58);
                gen.cargarByte(0x5B);
                gen.cargarByte(0x93);
                gen.cargarByte(0x99);
                gen.cargarByte(0xF7);
                gen.cargarByte(0xFB);
                gen.cargarByte(0x50);
            }
        }
    }
    
    private void factor(int tope) throws IOException{
        switch (codigo){
            case "ident":
                Ident ident = analsm.buscarIdent(analx.recuperoIdent(), tope);//**********************
                analsm.verificarIdent("Factor", ident);//**********************
                if(ident.getIdentificador().equals("VAR")){//Verifico que tipo de ident es y asigno
                    gen.cargarByte(0x8B);
                    gen.cargarByte(0x87);
                    gen.cargarInt(ident.getValorIdent());//MOVEMOS EL NUMERO DE LA VARIABLE QUE ESTA EN SU POSICION DE MEMORIA A EAX//YA ESTA BIEN
                }else{
                    gen.cargarByte(0xB8);
                    gen.cargarInt(ident.getValorIdent());//MOVEMOS EN EL NUMERO DE LA CONSTANTE A EAX
                }
                gen.cargarByte(0x50);// LO CARGAMOS EN LA PILA
                codigo = analx.escanear();
                break;
            case "Parentesis de apertura":
                codigo = analx.escanear();
                expresion(tope);
                if(codigo.equals("Parentesis de cierre")){
                    codigo = analx.escanear();
                }else MensajeDeError.mostrar(11,analx.devolverLinea());
                break;
            default:
                try{
                    Integer.parseInt(codigo);
                    gen.cargarByte(0xB8);
                    gen.cargarInt(Integer.parseInt(codigo));//MOVEMOS EL NUMERO A EAX
                    gen.cargarByte(0x50);//LO CARGAMOS EN LA PILA
                    codigo = analx.escanear();
                } catch (NumberFormatException excepcion) {
                    MensajeDeError.mostrar(3,analx.devolverLinea());
                }
        }
    }
}
