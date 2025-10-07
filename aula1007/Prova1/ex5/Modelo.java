package aula1007.Prova1.ex5;

public class Modelo extends AbsModelo {
    public Modelo(String content) {
        super(content);
    }
    
    public Modelo(Modelo clone) {
        super(clone);
    }
    
    public Modelo clone() {
        return new Modelo(this);
    }
}
