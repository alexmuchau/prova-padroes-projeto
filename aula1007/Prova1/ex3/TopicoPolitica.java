package aula1007.Prova1.ex3;

import java.util.ArrayList;

public class TopicoPolitica extends Topico {
    public TopicoPolitica() {
        this.observers = new ArrayList<>();
    }
    
    public void notifyAllObservers(String news) {
        for (Observer observer : observers) {
            observer.update("# Politica # - " + news);
        }
    }
    
    public void addObserver(Observer observer) {
        this.observers.add(observer);
    }
    
    public void addNews(String news) {
        notifyAllObservers(news);
    }
}
