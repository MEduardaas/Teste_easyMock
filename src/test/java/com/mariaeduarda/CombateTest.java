package com.mariaeduarda;

import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.easymock.EasyMock.verify;
import static org.junit.jupiter.api.Assertions.*;

class CombateTest {

    @Test
    void testeAtaque() { //testa o metodo realizarAtaque da classe Combate

        Atacante atacante = EasyMock.createMock(Atacante.class);
        EasyMock.expect(atacante.atacar()).andReturn(20);
        EasyMock.replay(atacante);

        Defensor defensor = EasyMock.createMock(Defensor.class);
        EasyMock.expect(defensor.defender(20)).andReturn(10);
        EasyMock.replay(defensor);

        Magia magia = EasyMock.createMock(Magia.class);
        EasyMock.replay(magia);

        Combate combate = new Combate(atacante, defensor, magia);

        // agora só verifica o resultado do metodo que usa os mocks
        assertEquals(10, combate.realizarAtaque());

        verify(atacante, defensor, magia);
    }
    @Test
    void usarMagia() { //testa o metodo usarMagia da classe Combate
        Magia magia = EasyMock.createMock(Magia.class);
        EasyMock.expect(magia.lancarMagia("Fogo")).andReturn("Explosao de Fogo!");
        EasyMock.replay(magia);

        Combate combate = new Combate(null, null, magia);
        assertEquals("Explosao de Fogo!", combate.usarMagia("Fogo"));

        verify(magia);
    }
    @Test
    void defesaInvalida() { //testa o metodo defesaInvalida da classe Combate
        Defensor defensor = EasyMock.createMock(Defensor.class);

        EasyMock.expect(defensor.defender(-10) ).andThrow(new ArithmeticException ("Defesa inválida!"));
        EasyMock.replay(defensor);//coloca o mock em modo de reprodução

        assertThrows(ArithmeticException.class, () -> defensor.defender(-10));
        verify(defensor); //valida se os metodos foram chamados conforme o esperado.
    }
    @Test
    void variosAtaques() {//testa o metodo variosAtaques da classe Combate
        Atacante atacante = EasyMock.createMock(Atacante.class);
        EasyMock.expect(atacante.atacar()).andReturn(10) //primeiro ataque retorna 10
                .andReturn(20)//segundo ataque retorna 20
                .andReturn(15);//terceiro ataque retorna 15
        EasyMock.replay(atacante);

        Defensor defensor = EasyMock.createMock(Defensor.class);
        EasyMock.expect(defensor.defender(10)).andReturn(5); // para o primeiro ataque de 10
        EasyMock.expect(defensor.defender(20)).andReturn(8) ; // para o segundo ataque de 20
        EasyMock.expect(defensor.defender(15)).andReturn(7); // para o terceiro ataque de 15

        EasyMock.replay(defensor); //coloca o mock em modo de reprodução

        Combate combate = new Combate(atacante, defensor, null);
        int resultado = combate.variosAtaques();
        assertEquals(20, resultado); //verifica se o resultado total dos ataques é 20 (5+8+7)

        verify(atacante, defensor); //valida se os metodos foram chamados conforme o esperado.
    }

}