package com.levi.evafans.validacao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.levi.evafans.model.Pergunta;

import org.junit.Before;
import org.junit.Test;

/**
 * Testes das regras de validação das perguntas (RF06).
 */
public class ValidadorPerguntaTest {

    private ValidadorPergunta validador;

    @Before
    public void setUp() {
        validador = new ValidadorPergunta();
    }

    private Pergunta perguntaValida() {
        return new Pergunta("Qual é o número da EVA pilotada por Shinji?",
                new String[]{"Unit-00", "Unit-01", "Unit-02", "Unit-03"},
                1, "EVAs", 1, "levi_nerv");
    }

    /** RF06: uma pergunta completa e correta passa sem erro. */
    @Test
    public void perguntaValidaPassa() throws DadosInvalidosException {
        validador.validar(perguntaValida());
    }

    /** RF06: enunciado vazio é recusado. */
    @Test
    public void enunciadoVazioFalha() {
        Pergunta p = perguntaValida();
        p.setEnunciado("   ");
        DadosInvalidosException e = assertThrows(DadosInvalidosException.class, () -> validador.validar(p));
        assertEquals("enunciado", e.getCampo());
    }

    /** RF06: enunciado curto demais é recusado. */
    @Test
    public void enunciadoCurtoFalha() {
        Pergunta p = perguntaValida();
        p.setEnunciado("EVA?");
        assertThrows(DadosInvalidosException.class, () -> validador.validar(p));
    }

    /** RF06: alternativa em branco é recusada e o campo é informado. */
    @Test
    public void alternativaVaziaFalha() {
        Pergunta p = perguntaValida();
        p.setAlternativas(new String[]{"Unit-00", "", "Unit-02", "Unit-03"});
        DadosInvalidosException e = assertThrows(DadosInvalidosException.class, () -> validador.validar(p));
        assertEquals("alternativaB", e.getCampo());
    }

    /** RF06: alternativas repetidas (ignorando maiúsculas) são recusadas. */
    @Test
    public void alternativasRepetidasFalham() {
        Pergunta p = perguntaValida();
        p.setAlternativas(new String[]{"Unit-00", "unit-00", "Unit-02", "Unit-03"});
        assertThrows(DadosInvalidosException.class, () -> validador.validar(p));
    }

    /** RF06: a alternativa correta precisa estar entre A e D. */
    @Test
    public void indiceCorretoForaDoIntervaloFalha() {
        Pergunta p = perguntaValida();
        p.setIndiceCorreto(4);
        DadosInvalidosException e = assertThrows(DadosInvalidosException.class, () -> validador.validar(p));
        assertEquals("correta", e.getCampo());
    }

    /** RF06: categoria fora da lista é recusada. */
    @Test
    public void categoriaInvalidaFalha() {
        Pergunta p = perguntaValida();
        p.setCategoria("Pokémon");
        assertThrows(DadosInvalidosException.class, () -> validador.validar(p));
    }

    /** RF06: dificuldade só vai de 1 a 3. */
    @Test
    public void dificuldadeInvalidaFalha() {
        Pergunta p = perguntaValida();
        p.setDificuldade(0);
        assertThrows(DadosInvalidosException.class, () -> validador.validar(p));
    }

    /** RF06: apelido com espaço ou símbolo é recusado. */
    @Test
    public void apelidoComEspacoFalha() {
        Pergunta p = perguntaValida();
        p.setAutor("levi nerv!");
        DadosInvalidosException e = assertThrows(DadosInvalidosException.class, () -> validador.validar(p));
        assertEquals("apelido", e.getCampo());
    }
}
