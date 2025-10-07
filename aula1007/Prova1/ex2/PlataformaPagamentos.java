package aula1007.Prova1.ex2;

public class PlataformaPagamentos {
    public Pagamento gerarIntegracao(String type) {
        if (type == "Cartao") {
            return new Cartao();
        }
        
        if (type == "Boleto") {
            return new Boleto();
        }
        
        return new Pix();
    }
    
}
