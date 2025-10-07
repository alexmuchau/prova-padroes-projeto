package aula1007.Prova1.ex3;

public class Observer {
    private int id;
    
    public Observer(int id) {
        this.id = id;
    }
    
    public void addTopico(Topico topico) {
        topico.addObserver(this);
    }
    
    public void update(String news) {
        System.out.println("obs:" + this.id + "| " + news);
    }
}
