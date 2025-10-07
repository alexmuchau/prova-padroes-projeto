package aula1007.Prova1.ex4;

public class Graficos extends FuncionalidadeRelatorio {
    public Graficos(IRelatorio relatorio) {
        super(relatorio);
    }
    
    public void exportPDF() {
        // Toda logica aqui
    }
    
    @Override
    public String getRelatorio() {
        return super.relatorio.getRelatorio() + "|| Muitos graficos ||";
    }
}
