package aula1007.Prova1.ex4;

abstract class FuncionalidadeRelatorio implements IRelatorio {
    protected IRelatorio relatorio;
    
    public FuncionalidadeRelatorio(IRelatorio relatorio) {
        this.relatorio = relatorio;
    }
}
