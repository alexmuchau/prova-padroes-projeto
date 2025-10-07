package aula1007.Prova1.ex5;

public class Main {
    public static void main(String[] args) {
        Modelo curriculo = new Modelo("Curriculo Alex Muchau....");
        
        Modelo curriculo_clone = curriculo.clone();
        
        curriculo.content = "Curriculo Escobar....";
        
        System.out.println(curriculo.content);
        System.out.println(curriculo_clone.content);
    }
}
