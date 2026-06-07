package Interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonagemTest {

    @Test
    void deveCalcularDanoNormal() {
        Personagem personagem = new Personagem();

        personagem.setDadoArma(8.0);
        personagem.setModificadorAtributo(3.0);

        assertEquals(11.0, personagem.calcularDanoNormal());
    }

    @Test
    void deveCalcularDanoCritico() {
        Personagem personagem = new Personagem();

        personagem.setDadoArma(8.0);
        personagem.setModificadorAtributo(3.0);

        assertEquals(19.0, personagem.calcularDanoCritico());
    }

    @Test
    void deveInterpretarExpressaoDeAdicao() {
        InterpretadorExpressao interpretador =
                new InterpretadorExpressoesAritmeticas("8 + 3");

        assertEquals(11.0, interpretador.interpretar());
    }

    @Test
    void deveInterpretarExpressaoDeMultiplicacaoEAdicao() {
        InterpretadorExpressao interpretador =
                new InterpretadorExpressoesAritmeticas("8 * 2 + 3");

        assertEquals(19.0, interpretador.interpretar());
    }
}