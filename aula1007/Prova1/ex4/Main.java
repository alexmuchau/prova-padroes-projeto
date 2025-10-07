package aula1007.Prova1.ex4;

public class Main {
    public static void main(String[] args) {
        IRelatorio relatorio = new Relatorio();
        relatorio = new Exportacao(relatorio);
        relatorio = new Graficos(relatorio);
        relatorio = new Estatisticas(relatorio);
        
        System.out.println(relatorio.getRelatorio());
    }
}
