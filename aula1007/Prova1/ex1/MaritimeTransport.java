package aula1007.Prova1.ex1;

public class MaritimeTransport extends Transport {
    public MaritimeTransport(int kms, double weight) {
        this.kms = kms;
        this.weight = weight;
    }
    
    public double get_cost() {
        // Tratativas personalizadas...
        return 5 * weight + kms;
    }
}
