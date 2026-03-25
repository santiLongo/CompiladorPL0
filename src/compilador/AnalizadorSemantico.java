package compilador;

public class AnalizadorSemantico {
    
    private Ident[] idents;
    private AnalizadorLexico analx;
    
    public AnalizadorSemantico(AnalizadorLexico analx){
        this.idents =  new Ident[30];
        this.analx = analx;
    }
    
    public void cargaIdent (int base, int tope, Ident ident){ 
        Ident identAux = ident;
        boolean v = false;
        int i = tope;
        while(i >= base){
            if(identAux.getNombre().equals(idents[i].getNombre())){
                v = true; 
            }
            i--;
        }
        if(v == false){
            idents[tope + 1] = identAux;
        }else MensajeDeError.mostrar(16,analx.devolverLinea());
    }
    
    public Ident buscarIdent(String nomIdent, int tope){
        int i = tope;
        while(i >= 0){
            if(nomIdent.equals(idents[i].getNombre())){
                return idents[i];  
            }
            i--;
        }
        
        MensajeDeError.mostrar(17,analx.devolverLinea());
        return new Ident();
    }
    
    public void verificarIdent(String tipo, Ident ident){
        switch(tipo){
            case "CALL":
                if(ident.getIdentificador().equals("PROCEDURE")){
                    
                }else MensajeDeError.mostrar(18,analx.devolverLinea());
                break;
            case "Asignacion":
                if(ident.getIdentificador().equals("VAR")){
                    
                }else MensajeDeError.mostrar(19,analx.devolverLinea());
                break;
            case "Factor":
                if(ident.getIdentificador().equals("VAR") || ident.getIdentificador().equals("CONST")){
                    
                }else MensajeDeError.mostrar(20,analx.devolverLinea());
                break;
            case "READLN":
                if(ident.getIdentificador().equals("VAR")){
                    
                }else MensajeDeError.mostrar(19,analx.devolverLinea());
                break;    
        }
    }

    public Ident[] getIdents() {
        return idents;
    }
    
}
