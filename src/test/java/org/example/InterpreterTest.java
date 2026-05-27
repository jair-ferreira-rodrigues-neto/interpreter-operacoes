package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InterpreterTest {

    @Test
    public void testInterpretacaoExpressaoMatematica() {
        Expressao dez = new Numero(10);
        Expressao cinco = new Numero(5);
        Expressao tres = new Numero(3);

        Expressao soma = new Somar(dez, cinco);

        Expressao subtracaoFinal = new Subtrair(soma, tres);

        assertEquals(12, subtracaoFinal.interpretar());
    }
}