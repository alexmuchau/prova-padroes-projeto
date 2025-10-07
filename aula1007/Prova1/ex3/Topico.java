package aula1007.Prova1.ex3;

import java.util.List;

public abstract class Topico {
    protected List<Observer> observers;
    
    public abstract void notifyAllObservers(String news);
    public abstract void addObserver(Observer observer);
    public abstract void addNews(String news);
}
