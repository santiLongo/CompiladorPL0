//Los PROCEDURE deben guardar en valosIdent las posiciones en la que incian. 
//Las VAR deben iniciar en 0 y sumar 4 a cada uno que se vaya agregando.
//Las CONST deben guardar hardcodeado el valor que se asigna.

package compilador;

public class Ident {

    private String nombre;
    private String identificador;
    private int valorIdent;
    
    public Ident(){
        this.identificador = "";
        this.nombre = "";
        this.valorIdent = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public int getValorIdent() {
        return valorIdent;
    }

    public void setValorIdent(int valorIdent) {
        this.valorIdent = valorIdent;
    }
    
    
}
