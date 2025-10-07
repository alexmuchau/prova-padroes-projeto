package aula1007.Prova1.ex4;

public class Estatisticas extends FuncionalidadeRelatorio {
    public Estatisticas(IRelatorio relatorio) {
        super(relatorio);
    }
    
    public void exportPDF() {
        // Toda logica aqui
    }
    
    @Override
    public String getRelatorio() {
        return super.relatorio.getRelatorio() + "|| Varias estatisticas ||";
    }
}
