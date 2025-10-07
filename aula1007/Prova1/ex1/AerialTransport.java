package aula1007.Prova1.ex1;

public class AerialTransport extends Transport {
    public AerialTransport(int kms, double weight) {
        this.kms = kms;
        this.weight = weight;
    }
    
    public double get_cost() {
        return 2 * weight;
    }
}