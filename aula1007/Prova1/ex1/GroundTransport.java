package aula1007.Prova1.ex1;

public class GroundTransport extends Transport {
    public GroundTransport(int kms, double weight) {
        this.kms = kms;
        this.weight = weight;
    }
    
    public double get_cost() {
        return 0.5 * kms;
    }
}