package aula1007.Prova1.ex5;

interface Prototype {
    Prototype clone();
}

public abstract class AbsModelo implements Prototype {
    public String content;
    
    @Override
    public abstract AbsModelo clone();
    
    public AbsModelo(String content) {
        this.content = content;
    }
    
    public AbsModelo(AbsModelo modelo) {
        this(modelo.content);
    }
}
