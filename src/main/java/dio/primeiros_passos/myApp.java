package dio.primeiros_passos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
@Component

public class myApp implements CommandLineRunner {
    @Autowired
    private Calculadora Calculadora;
    @Override
    public void run(String... args) throws Exception {
        System.out.println("O resultado da soma é: " + Calculadora.somar(4, 9));
    }
}
