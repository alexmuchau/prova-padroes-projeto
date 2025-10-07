package aula1007.Prova1.ex1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        GroundTransport t1 = new GroundTransport(10, 12);
        AerialTransport t2 = new AerialTransport(10, 12);
        MaritimeTransport t4 = new MaritimeTransport(10, 12);
        GroundTransport t3 = new GroundTransport(50, 20);
        
        System.out.println(t1.get_cost());
        System.out.println(t2.get_cost());
        System.out.println(t3.get_cost());
        System.out.println(t4.get_cost());
    }
}
