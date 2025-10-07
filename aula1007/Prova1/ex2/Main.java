package aula1007.Prova1.ex2;

public class Main {
    public static void main(String[] args) {
        PlataformaPagamentos factory = new PlataformaPagamentos();
        
        Pagamento boleto = factory.gerarIntegracao("Boleto");
        Pagamento cartao = factory.gerarIntegracao("Cartao");
        Pagamento pix = factory.gerarIntegracao("Pix");
        
        boleto.gerarCobranca();
        cartao.gerarCobranca();
        pix.gerarCobranca();
    }
}
