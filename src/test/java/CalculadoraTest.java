import org.example.Calculadora;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {
    double valorA = 20;
    double valorB = 10;

    //A = Arrange = Preparação em massa
    // A = Act =Ação/Fazer
    // A= Assert/ Verificar

    private Calculadora calculadora;

    @BeforeEach
    public void setUp(){
        calculadora = new Calculadora();
        System.out.println("Antes de cada...");
    }

    @Test
    public void somarDoisValores(){
        Calculadora calculadora = new Calculadora();

        double resultado = calculadora.somar(valorA, valorB);

        Assertions.assertEquals(30,resultado);
    }

    @Test
    public void diminuirDoisValores(){
        double resultado = calculadora.diminuir(valorA, valorB);

        Assertions.assertEquals(10,resultado);
    }

    @Test
    public void multiplicarDoisValores(){
        double resultado = calculadora.multiplicar(valorA, valorB);

        Assertions.assertEquals(200,resultado);
    }

    @Test
    public void dividiDoisValores(){
        double resultado = calculadora.divisao(valorA, valorB);

        Assertions.assertEquals(2,resultado);
    }
}
