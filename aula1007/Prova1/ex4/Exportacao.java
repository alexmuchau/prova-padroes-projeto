package aula1007.Prova1.ex4;

public class Exportacao extends FuncionalidadeRelatorio {
    public Exportacao(IRelatorio relatorio) {
        super(relatorio);
    }
    
    public void exportPDF() {
        // Toda logica aqui
        System.out.println("EXPORTADO!");
    }
    
    @Override
    public String getRelatorio() {
        exportPDF();
        return super.relatorio.getRelatorio();
    }
}
