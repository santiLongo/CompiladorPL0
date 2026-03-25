package compilador;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.ArrayList;


public class GeneradorDeCodigo {
    
    private final ArrayList<Byte> instrucciones;
    
    public GeneradorDeCodigo(){
        this.instrucciones = new ArrayList<Byte>();
        cargarParteLongFija();
    }
    
    public void volcarMemEnArch(String programa) throws IOException{
        int i = 0;
        String aux = "";
        while(programa.charAt(i)!='.'){
            aux = aux + programa.charAt(i);
            i++;
        }
        aux = aux + "_santi.exe";
        
        FileOutputStream fos = new FileOutputStream(aux);
        BufferedOutputStream bos = new BufferedOutputStream(fos);
        DataOutputStream dos = new DataOutputStream(bos);
        
        i = 0;
        while(i < instrucciones.size()){
            dos.writeByte(instrucciones.get(i));
            i++;
        }
        dos.close();
        bos.close();
        fos.close();
            
    }
    
    public void cargarByte(int valor){
        this.instrucciones.add((byte)valor);
    }
    
    public void cargarInt(int valor){
        
        int resul = (valor) & (0x000000FF);
        cargarByte(resul);
        //EntradaSalida.mostrarString(Integer.toHexString(resul));
        resul = ((valor) & (0x0000FF00)) >> 8;
        cargarByte(resul);
        //EntradaSalida.mostrarString(Integer.toHexString(resul));
        resul = ((valor) & (0x00FF0000)) >> 16;
        cargarByte(resul);
        //EntradaSalida.mostrarString(Integer.toHexString(resul));
        resul = ((valor) & (0xFF000000)) >> 24;
        cargarByte(resul);
        //EntradaSalida.mostrarString(Integer.toHexString(resul));
    }
    
    public void cargarByteEn(int valor, int pos){
        this.instrucciones.set(pos, (byte)valor);
    }
    
    public void cargarIntEn(int valor, int pos){
        
        int resul = (valor) & (0x000000FF);
        cargarByteEn(resul,pos);
        resul = ((valor) & (0x0000FF00)) >> 8;
        cargarByteEn(resul,pos+1);
        resul = ((valor) & (0x00FF0000)) >> 16;
        cargarByteEn(resul,pos+2);
        resul = ((valor) & (0xFF000000)) >> 24;
        cargarByteEn(resul,pos+3);
    }
    
    public int leerIntEn(int posicion){
        int resul = 0;
        resul = resul + instrucciones.get(posicion);
        resul = resul + (instrucciones.get(posicion+1)<< 8);
        resul = resul + (instrucciones.get(posicion+2)<< 16);
        resul = resul + (instrucciones.get(posicion+3)<< 24);
        return resul;
    }
    
    public int longitud(){
        return instrucciones.size();
    }
    
    private void cargarParteLongFija(){
        instrucciones.add((byte)0x4D); // 'M'  (Magic number) 
        instrucciones.add((byte)0x5A); // 'Z' 
        instrucciones.add((byte)0x60); // Bytes on last block 
        instrucciones.add((byte)0x01); // (1 bl. = 512 bytes) 
        instrucciones.add((byte)0x01); // Number of blocks 
        instrucciones.add((byte)0x00); // in the EXE file 
        instrucciones.add((byte)0x00); // Number of re- 
        instrucciones.add((byte)0x00); // location entries 
        instrucciones.add((byte)0x04); // Size of header 
        instrucciones.add((byte)0x00); // (x 16 bytes) 
        instrucciones.add((byte)0x00); // Minimum extra 
        instrucciones.add((byte)0x00); // paragraphs needed 
        instrucciones.add((byte)0xFF); // Maximum extra 
        instrucciones.add((byte)0xFF); // paragraphs needed 
        instrucciones.add((byte)0x00); // Initial (relative) 
        instrucciones.add((byte)0x00); // SS value 
        instrucciones.add((byte)0x60); // Initial SP value 
        instrucciones.add((byte)0x01); 
        instrucciones.add((byte)0x00); // Checksum 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Initial IP value 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Initial (relative) 
        instrucciones.add((byte)0x00); // CS value 
        instrucciones.add((byte)0x40); // Offset of the 1st 
        instrucciones.add((byte)0x00); // relocation item 
        instrucciones.add((byte)0x00); // Overlay number. 
        instrucciones.add((byte)0x00); // (0 = main program) 
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // OEM identifier 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // OEM information 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Reserved word 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xA0); // Start of the COFF 
        instrucciones.add((byte)0x00); // header 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x0E); // PUSH CS 
        instrucciones.add((byte)0x1F); // POP DS 
        instrucciones.add((byte)0xBA); // MOV DX,000E 
        instrucciones.add((byte)0x0E); 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xB4); // MOV AH,09 
        instrucciones.add((byte)0x09);
        instrucciones.add((byte)0xCD); // INT 21 
        instrucciones.add((byte)0x21);
        instrucciones.add((byte)0xB8); // MOV AX,4C01 
        instrucciones.add((byte)0x01); 
        instrucciones.add((byte)0x4C);
        instrucciones.add((byte)0xCD); // INT 21 
        instrucciones.add((byte)0x21); 
        instrucciones.add((byte)0x54); // 'T' 
        instrucciones.add((byte)0x68); // 'h' 
        instrucciones.add((byte)0x69); // 'i' 
        instrucciones.add((byte)0x73); // 's' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x70); // 'p' 
        instrucciones.add((byte)0x72); // 'r' 
        instrucciones.add((byte)0x6F); // 'o' 
        instrucciones.add((byte)0x67); // 'g' 
        instrucciones.add((byte)0x72); // 'r' 
        instrucciones.add((byte)0x61); // 'a' 
        instrucciones.add((byte)0x6D); // 'm' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x69); // 'i' 
        instrucciones.add((byte)0x73); // 's' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x61); // 'a' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x57); // 'W' 
        instrucciones.add((byte)0x69); // 'i' 
        instrucciones.add((byte)0x6E); // 'n' 
        instrucciones.add((byte)0x33); // '3' 
        instrucciones.add((byte)0x32); // '2' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x63); // 'c' 
        instrucciones.add((byte)0x6F); // 'o' 
        instrucciones.add((byte)0x6E); // 'n' 
        instrucciones.add((byte)0x73); // 's' 
        instrucciones.add((byte)0x6F); // 'o' 
        instrucciones.add((byte)0x6C); // 'l' 
        instrucciones.add((byte)0x65); // 'e' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x61); // 'a' 
        instrucciones.add((byte)0x70); // 'p' 
        instrucciones.add((byte)0x70); // 'p' 
        instrucciones.add((byte)0x6C); // 'l' 
        instrucciones.add((byte)0x69); // 'i' 
        instrucciones.add((byte)0x63); // 'c' 
        instrucciones.add((byte)0x61); // 'a' 
        instrucciones.add((byte)0x74); // 't' 
        instrucciones.add((byte)0x69); // 'i' 
        instrucciones.add((byte)0x6F); // 'o' 
        instrucciones.add((byte)0x6E); // 'n' 
        instrucciones.add((byte)0x2E); // '.' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x49); // 'I' 
        instrucciones.add((byte)0x74); // 't' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x63); // 'c' 
        instrucciones.add((byte)0x61); // 'a' 
        instrucciones.add((byte)0x6E); // 'n' 
        instrucciones.add((byte)0x6E); // 'n' 
        instrucciones.add((byte)0x6F); // 'o' 
        instrucciones.add((byte)0x74); // 't' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x62); // 'b' 
        instrucciones.add((byte)0x65); // 'e' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x72); // 'r' 
        instrucciones.add((byte)0x75); // 'u' 
        instrucciones.add((byte)0x6E); // 'n' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x75); // 'u' 
        instrucciones.add((byte)0x6E); // 'n' 
        instrucciones.add((byte)0x64); // 'd' 
        instrucciones.add((byte)0x65); // 'e' 
        instrucciones.add((byte)0x72); // 'r' 
        instrucciones.add((byte)0x20); // ' ' 
        instrucciones.add((byte)0x4D); // 'M' 
        instrucciones.add((byte)0x53); // 'S' 
        instrucciones.add((byte)0x2D); // '-' 
        instrucciones.add((byte)0x44); // 'D' 
        instrucciones.add((byte)0x4F); // 'O' 
        instrucciones.add((byte)0x53); // 'S' 
        instrucciones.add((byte)0x2E); // '.' 
        instrucciones.add((byte)0x0D); // Carriage return 
        instrucciones.add((byte)0x0A); // Line feed 
        instrucciones.add((byte)0x24); // String end ('$') 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x50); // 'P' 
        instrucciones.add((byte)0x45); // 'E' 
        instrucciones.add((byte)0x00); // '\0' 
        instrucciones.add((byte)0x00); // '\0' 
        instrucciones.add((byte)0x4C); // Machine: 
        instrucciones.add((byte)0x01); // >= Intel 386 
        instrucciones.add((byte)0x01); // Number of 
        instrucciones.add((byte)0x00); // sections 
        instrucciones.add((byte)0x00); // Time/Date stamp 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x53); 
        instrucciones.add((byte)0x4C); 
        instrucciones.add((byte)0x00); // Pointer to symbol 
        instrucciones.add((byte)0x00); // table 
        instrucciones.add((byte)0x00); // (deprecated) 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Number of symbols 
        instrucciones.add((byte)0x00); // (deprecated) 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0xE0); // Size of optional 
        instrucciones.add((byte)0x00); // header 
        instrucciones.add((byte)0x02); // Characteristics: 
        instrucciones.add((byte)0x01); // 32BIT_MACHINE EXE
        instrucciones.add((byte)0x0B); // Magic number 
        instrucciones.add((byte)0x01); // (010B = PE32) 
        instrucciones.add((byte)0x01);// Maj.Linker Version 
        instrucciones.add((byte)0x00);// Min.Linker Version 
        instrucciones.add((byte)0x00); // Size of code 
        instrucciones.add((byte)0x06); // (text) section 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Size of 
        instrucciones.add((byte)0x00); // initialized data 
        instrucciones.add((byte)0x00); // section 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Size of 
        instrucciones.add((byte)0x00); // uninitialized 
        instrucciones.add((byte)0x00); // data section 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Starting address 
        instrucciones.add((byte)0x15); // relative to the 
        instrucciones.add((byte)0x00); // image base 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Base of code 
        instrucciones.add((byte)0x10); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Base of data 
        instrucciones.add((byte)0x20); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Image base 
        instrucciones.add((byte)0x00); // (Preferred 
        instrucciones.add((byte)0x40); // address of image 
        instrucciones.add((byte)0x00); // when loaded) 
        instrucciones.add((byte)0x00); // Section alignment 
        instrucciones.add((byte)0x10); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // File alignment 
        instrucciones.add((byte)0x02); // (Default is 512) 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x04); // Major OS version 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Minor OS version 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00);// Maj. image version 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00);// Min. image version 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x04);// Maj.subsystem ver. 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00);// Min.subsystem ver. 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Win32 version 
        instrucciones.add((byte)0x00); // (Reserved, must 
        instrucciones.add((byte)0x00); // be zero) 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00);// Size of image 
        instrucciones.add((byte)0x20);// (It must be a  
        instrucciones.add((byte)0x00);// multiple of the  
        instrucciones.add((byte)0x00);// section alignment) 
        instrucciones.add((byte)0x00); // Size of headers 
        instrucciones.add((byte)0x02); // (rounded up to a 
        instrucciones.add((byte)0x00); // multiple of the 
        instrucciones.add((byte)0x00); // file alignment) 
        instrucciones.add((byte)0x00); // Checksum 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x03); // Windows subsystem 
        instrucciones.add((byte)0x00); // (03 = console) 
        instrucciones.add((byte)0x00); // DLL charac
        instrucciones.add((byte)0x00); // teristics 
        instrucciones.add((byte)0x00); // Size of stack 
        instrucciones.add((byte)0x00); // reserve 
        instrucciones.add((byte)0x10); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Size of stack 
        instrucciones.add((byte)0x10); // commit 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Size of heap 
        instrucciones.add((byte)0x00); // reserve 
        instrucciones.add((byte)0x10); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Size of heap 
        instrucciones.add((byte)0x10); // commit 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Loader flags 
        instrucciones.add((byte)0x00); // (Reserved, must 
        instrucciones.add((byte)0x00); // be zero) 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x10); // Number of 
        instrucciones.add((byte)0x00); // relative virtual 
        instrucciones.add((byte)0x00); // addresses (RVAs) 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); // Export Table 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x1C); // Import Table 
        instrucciones.add((byte)0x10); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x28); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Resource Table 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Exception Table 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Certificate Table 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Base Relocation 
        instrucciones.add((byte)0x00); // Table 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Debug 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Architecture 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Global Ptr 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // TLS Table 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Load Config Table 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Bound Import 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // IAT 
        instrucciones.add((byte)0x10); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x1C); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Delay Import 
        instrucciones.add((byte)0x00); // Descriptor 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // CLR Runtime 
        instrucciones.add((byte)0x00); // Header 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Reserved, must be 
        instrucciones.add((byte)0x00); // zero 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x2E); // '.' (Name) 
        instrucciones.add((byte)0x74); // 't' 
        instrucciones.add((byte)0x65); // 'e' 
        instrucciones.add((byte)0x78); // 'x' 
        instrucciones.add((byte)0x74); // 't' 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x24); // Virtual size 
        instrucciones.add((byte)0x05); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Virtual address 
        instrucciones.add((byte)0x10); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Size of raw data 
        instrucciones.add((byte)0x06); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Pointer to 
        instrucciones.add((byte)0x02); // raw data 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Pointer to 
        instrucciones.add((byte)0x00); // relocations 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Pointer to 
        instrucciones.add((byte)0x00); // line numbers 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); 
        instrucciones.add((byte)0x00); // Number of 
        instrucciones.add((byte)0x00); // relocations 
        instrucciones.add((byte)0x00); // Number of 
        instrucciones.add((byte)0x00); // line numbers 
        instrucciones.add((byte)0x20); // Characteristics 
        instrucciones.add((byte)0x00); // (Readable,  
        instrucciones.add((byte)0x00); // Writeable & 
        instrucciones.add((byte)0xE0); // Executable)
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x6E);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x7C);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x8C);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x98);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xA4);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xB6);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x44);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x4B);
        instrucciones.add((byte)0x45);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0x4E);
        instrucciones.add((byte)0x45);
        instrucciones.add((byte)0x4C);
        instrucciones.add((byte)0x33);
        instrucciones.add((byte)0x32);
        instrucciones.add((byte)0x2E);
        instrucciones.add((byte)0x64);
        instrucciones.add((byte)0x6C);
        instrucciones.add((byte)0x6C);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x6E);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x7C);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x8C);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x98);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xA4);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xB6);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x45);
        instrucciones.add((byte)0x78);
        instrucciones.add((byte)0x69);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0x50);
        instrucciones.add((byte)0x72);
        instrucciones.add((byte)0x6F);
        instrucciones.add((byte)0x63);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x73);
        instrucciones.add((byte)0x73);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x47);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0x53);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0x64);
        instrucciones.add((byte)0x48);
        instrucciones.add((byte)0x61);
        instrucciones.add((byte)0x6E);
        instrucciones.add((byte)0x64);
        instrucciones.add((byte)0x6C);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x61);
        instrucciones.add((byte)0x64);
        instrucciones.add((byte)0x46);
        instrucciones.add((byte)0x69);
        instrucciones.add((byte)0x6C);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x57);
        instrucciones.add((byte)0x72);
        instrucciones.add((byte)0x69);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x46);
        instrucciones.add((byte)0x69);
        instrucciones.add((byte)0x6C);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x47);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0x43);
        instrucciones.add((byte)0x6F);
        instrucciones.add((byte)0x6E);
        instrucciones.add((byte)0x73);
        instrucciones.add((byte)0x6F);
        instrucciones.add((byte)0x6C);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x4D);
        instrucciones.add((byte)0x6F);
        instrucciones.add((byte)0x64);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x53);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0x43);
        instrucciones.add((byte)0x6F);
        instrucciones.add((byte)0x6E);
        instrucciones.add((byte)0x73);
        instrucciones.add((byte)0x6F);
        instrucciones.add((byte)0x6C);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x4D);
        instrucciones.add((byte)0x6F);
        instrucciones.add((byte)0x64);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x50);
        instrucciones.add((byte)0xA2);
        instrucciones.add((byte)0x1C);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x31);
        instrucciones.add((byte)0xC0);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0x05);
        instrucciones.add((byte)0x2C);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x0D);
        instrucciones.add((byte)0x6A);
        instrucciones.add((byte)0xF5);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x15);
        instrucciones.add((byte)0x04);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xA3);
        instrucciones.add((byte)0x2C);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x6A);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x68);
        instrucciones.add((byte)0x30);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x6A);
        instrucciones.add((byte)0x01);
        instrucciones.add((byte)0x68);
        instrucciones.add((byte)0x1C);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x50);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x15);
        instrucciones.add((byte)0x0C);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x09);
        instrucciones.add((byte)0xC0);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0x6A);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x15);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x81);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x30);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x01);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0xEC);
        instrucciones.add((byte)0x58);
        instrucciones.add((byte)0xC3);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x57);
        instrucciones.add((byte)0x72);
        instrucciones.add((byte)0x69);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x20);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x72);
        instrucciones.add((byte)0x72);
        instrucciones.add((byte)0x6F);
        instrucciones.add((byte)0x72);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x60);
        instrucciones.add((byte)0x31);
        instrucciones.add((byte)0xC0);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0x05);
        instrucciones.add((byte)0xCC);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x37);
        instrucciones.add((byte)0x6A);
        instrucciones.add((byte)0xF6);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x15);
        instrucciones.add((byte)0x04);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xA3);
        instrucciones.add((byte)0xCC);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x68);
        instrucciones.add((byte)0xD0);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x50);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x15);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0x25);
        instrucciones.add((byte)0xD0);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xF9);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x35);
        instrucciones.add((byte)0xD0);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x35);
        instrucciones.add((byte)0xCC);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x15);
        instrucciones.add((byte)0x14);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xA1);
        instrucciones.add((byte)0xCC);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x6A);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x68);
        instrucciones.add((byte)0xD4);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x6A);
        instrucciones.add((byte)0x01);
        instrucciones.add((byte)0x68);
        instrucciones.add((byte)0xBE);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x50);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x15);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x09);
        instrucciones.add((byte)0xC0);
        instrucciones.add((byte)0x61);
        instrucciones.add((byte)0x90);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0x6A);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x15);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0xB6);
        instrucciones.add((byte)0x05);
        instrucciones.add((byte)0xBE);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x81);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0xD4);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x01);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0x05);
        instrucciones.add((byte)0xB8);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xC3);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x61);
        instrucciones.add((byte)0x64);
        instrucciones.add((byte)0x20);
        instrucciones.add((byte)0x65);
        instrucciones.add((byte)0x72);
        instrucciones.add((byte)0x72);
        instrucciones.add((byte)0x6F);
        instrucciones.add((byte)0x72);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x60);
        instrucciones.add((byte)0x89);
        instrucciones.add((byte)0xC6);
        instrucciones.add((byte)0x30);
        instrucciones.add((byte)0xC0);
        instrucciones.add((byte)0x02);
        instrucciones.add((byte)0x06);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0x46);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xE1);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xEB);
        instrucciones.add((byte)0xF2);
        instrucciones.add((byte)0x61);
        instrucciones.add((byte)0x90);
        instrucciones.add((byte)0xC3);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x04);
        instrucciones.add((byte)0x30);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xC9);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xC3);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x0D);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xB9);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x0A);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xB2);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xC3);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x4E);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x2D);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xA2);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x02);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xCB);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x01);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xC4);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x04);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xBD);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x07);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xB6);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x04);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xAF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xA8);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xA1);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x06);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x9A);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x04);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x93);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x8C);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xC3);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x7D);
        instrucciones.add((byte)0x0B);
        instrucciones.add((byte)0x50);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x2D);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x4C);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x58);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xD8);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x0A);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x8C);
        instrucciones.add((byte)0xEF);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x64);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x8C);
        instrucciones.add((byte)0xD1);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x8C);
        instrucciones.add((byte)0xB3);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x27);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x8C);
        instrucciones.add((byte)0x95);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0xA0);
        instrucciones.add((byte)0x86);
        instrucciones.add((byte)0x01);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x7C);
        instrucciones.add((byte)0x7B);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x42);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x7C);
        instrucciones.add((byte)0x61);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0x96);
        instrucciones.add((byte)0x98);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x7C);
        instrucciones.add((byte)0x47);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xE1);
        instrucciones.add((byte)0xF5);
        instrucciones.add((byte)0x05);
        instrucciones.add((byte)0x7C);
        instrucciones.add((byte)0x2D);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xCA);
        instrucciones.add((byte)0x9A);
        instrucciones.add((byte)0x3B);
        instrucciones.add((byte)0x7C);
        instrucciones.add((byte)0x13);
        instrucciones.add((byte)0xBA);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xBB);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xCA);
        instrucciones.add((byte)0x9A);
        instrucciones.add((byte)0x3B);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x18);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x58);
        instrucciones.add((byte)0xBA);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xBB);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xE1);
        instrucciones.add((byte)0xF5);
        instrucciones.add((byte)0x05);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x05);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x58);
        instrucciones.add((byte)0xBA);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xBB);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0x96);
        instrucciones.add((byte)0x98);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xF2);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x58);
        instrucciones.add((byte)0xBA);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xBB);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x42);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xDF);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x58);
        instrucciones.add((byte)0xBA);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xBB);
        instrucciones.add((byte)0xA0);
        instrucciones.add((byte)0x86);
        instrucciones.add((byte)0x01);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xCC);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x58);
        instrucciones.add((byte)0xBA);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xBB);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x27);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xB9);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x58);
        instrucciones.add((byte)0xBA);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xBB);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xA6);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x58);
        instrucciones.add((byte)0xBA);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xBB);
        instrucciones.add((byte)0x64);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x93);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x58);
        instrucciones.add((byte)0xBA);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xBB);
        instrucciones.add((byte)0x0A);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x52);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x58);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x7A);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xC3);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x15);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x10);
        instrucciones.add((byte)0x40);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xB9);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xB3);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0x51);
        instrucciones.add((byte)0x53);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xA2);
        instrucciones.add((byte)0xFD);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x5B);
        instrucciones.add((byte)0x59);
        instrucciones.add((byte)0x3C);
        instrucciones.add((byte)0x0D);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x84);
        instrucciones.add((byte)0x34);
        instrucciones.add((byte)0x01);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x3C);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x84);
        instrucciones.add((byte)0x94);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x3C);
        instrucciones.add((byte)0x2D);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x84);
        instrucciones.add((byte)0x09);
        instrucciones.add((byte)0x01);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x3C);
        instrucciones.add((byte)0x30);
        instrucciones.add((byte)0x7C);
        instrucciones.add((byte)0xDB);
        instrucciones.add((byte)0x3C);
        instrucciones.add((byte)0x39);
        instrucciones.add((byte)0x7F);
        instrucciones.add((byte)0xD7);
        instrucciones.add((byte)0x2C);
        instrucciones.add((byte)0x30);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0xD0);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x02);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x0C);
        instrucciones.add((byte)0x81);
        instrucciones.add((byte)0xF9);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x04);
        instrucciones.add((byte)0x3C);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0xBF);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x0A);
        instrucciones.add((byte)0x3C);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x04);
        instrucciones.add((byte)0xB3);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xEB);
        instrucciones.add((byte)0x02);
        instrucciones.add((byte)0xB3);
        instrucciones.add((byte)0x01);
        instrucciones.add((byte)0x81);
        instrucciones.add((byte)0xF9);
        instrucciones.add((byte)0xCC);
        instrucciones.add((byte)0xCC);
        instrucciones.add((byte)0xCC);
        instrucciones.add((byte)0x0C);
        instrucciones.add((byte)0x7F);
        instrucciones.add((byte)0xA8);
        instrucciones.add((byte)0x81);
        instrucciones.add((byte)0xF9);
        instrucciones.add((byte)0x34);
        instrucciones.add((byte)0x33);
        instrucciones.add((byte)0x33);
        instrucciones.add((byte)0xF3);
        instrucciones.add((byte)0x7C);
        instrucciones.add((byte)0xA0);
        instrucciones.add((byte)0x88);
        instrucciones.add((byte)0xC7);
        instrucciones.add((byte)0xB8);
        instrucciones.add((byte)0x0A);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xE9);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0xF8);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x7F);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x13);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x07);
        instrucciones.add((byte)0x7E);
        instrucciones.add((byte)0x0E);
        instrucciones.add((byte)0xE9);
        instrucciones.add((byte)0x7F);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x8F);
        instrucciones.add((byte)0x76);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB9);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x88);
        instrucciones.add((byte)0xF9);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x02);
        instrucciones.add((byte)0x74);
        instrucciones.add((byte)0x04);
        instrucciones.add((byte)0x01);
        instrucciones.add((byte)0xC1);
        instrucciones.add((byte)0xEB);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0x29);
        instrucciones.add((byte)0xC8);
        instrucciones.add((byte)0x91);
        instrucciones.add((byte)0x88);
        instrucciones.add((byte)0xF8);
        instrucciones.add((byte)0x51);
        instrucciones.add((byte)0x53);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xC3);
        instrucciones.add((byte)0xFD);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x5B);
        instrucciones.add((byte)0x59);
        instrucciones.add((byte)0xE9);
        instrucciones.add((byte)0x53);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x84);
        instrucciones.add((byte)0x4A);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x51);
        instrucciones.add((byte)0x53);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x7A);
        instrucciones.add((byte)0xFC);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x20);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x73);
        instrucciones.add((byte)0xFC);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x6C);
        instrucciones.add((byte)0xFC);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x5B);
        instrucciones.add((byte)0x59);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x07);
        instrucciones.add((byte)0xB3);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0xE9);
        instrucciones.add((byte)0x25);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x02);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x81);
        instrucciones.add((byte)0xF9);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x07);
        instrucciones.add((byte)0xB3);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0xE9);
        instrucciones.add((byte)0x11);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x89);
        instrucciones.add((byte)0xC8);
        instrucciones.add((byte)0xB9);
        instrucciones.add((byte)0x0A);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0xBA);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x3D);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x7D);
        instrucciones.add((byte)0x08);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xD8);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xF9);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xD8);
        instrucciones.add((byte)0xEB);
        instrucciones.add((byte)0x02);
        instrucciones.add((byte)0xF7);
        instrucciones.add((byte)0xF9);
        instrucciones.add((byte)0x89);
        instrucciones.add((byte)0xC1);
        instrucciones.add((byte)0x81);
        instrucciones.add((byte)0xF9);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x85);
        instrucciones.add((byte)0xE6);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x02);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x84);
        instrucciones.add((byte)0xDD);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB3);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0xE9);
        instrucciones.add((byte)0xD6);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x85);
        instrucciones.add((byte)0xCD);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xB0);
        instrucciones.add((byte)0x2D);
        instrucciones.add((byte)0x51);
        instrucciones.add((byte)0x53);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0xFD);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x5B);
        instrucciones.add((byte)0x59);
        instrucciones.add((byte)0xB3);
        instrucciones.add((byte)0x02);
        instrucciones.add((byte)0xE9);
        instrucciones.add((byte)0xBB);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x03);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x84);
        instrucciones.add((byte)0xB2);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x80);
        instrucciones.add((byte)0xFB);
        instrucciones.add((byte)0x02);
        instrucciones.add((byte)0x75);
        instrucciones.add((byte)0x0C);
        instrucciones.add((byte)0x81);
        instrucciones.add((byte)0xF9);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x00);
        instrucciones.add((byte)0x0F);
        instrucciones.add((byte)0x84);
        instrucciones.add((byte)0xA1);
        instrucciones.add((byte)0xFE);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x51);
        instrucciones.add((byte)0xE8);
        instrucciones.add((byte)0x14);
        instrucciones.add((byte)0xFD);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0xFF);
        instrucciones.add((byte)0x59);
        instrucciones.add((byte)0x89);
        instrucciones.add((byte)0xC8);
        instrucciones.add((byte)0xC3);
    }
    
}
 
