package br.com.diogoAntunes;

import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;



public class TesteStreaM {
    @Test
    public void Testezao() {
        List<Pessoa> pessoas = Arrays.asList(
                new Pessoa("1", "Maria", "Feminino"),
                new Pessoa("2", "Fernanda", "Feminino"),
                new Pessoa("3", "Gabriel", "Masculino"),
                new Pessoa("4", "André", "Masculino"),
                new Pessoa("5", "Andreia", "Feminino")
        );
        List<String> nomesFemininos = pessoas.stream()
                .filter(s -> s.getSexo().equals("Feminino"))
                .map(Pessoa::getNome)
                .toList();

        List<String> listaEsperada = pessoas.stream()
                .filter(s -> s.getSexo().equals("Feminino"))
                .map(Pessoa::getNome)
                .toList();
        Assert.assertEquals(listaEsperada, nomesFemininos);

    }
}
