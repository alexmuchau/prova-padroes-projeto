package aula1007.Prova1.ex3;

public class Main {
    public static void main(String[] args) {
        TopicoEsportes esportes = new TopicoEsportes();
        TopicoPolitica politica = new TopicoPolitica();
        TopicoTecnologia tech = new TopicoTecnologia();
        
        Observer obs1 = new Observer(0);
        Observer obs2 = new Observer(1);
        Observer obs3 = new Observer(2);
        
        obs1.addTopico(tech);
        obs1.addTopico(esportes);
        obs1.addTopico(politica);
        
        obs2.addTopico(politica);
        
        obs3.addTopico(tech);
        
        esportes.addNews("CR7 no vasco!");
        politica.addNews("Brasil compra o Estados Unidos!");
        tech.addNews("A bolha da IA finalmente estoura");
    }
}
