package br.com.diogoAntunes;

import org.junit.Assert;
import org.junit.Test;

public class Teste {
    @Test
    public void teste(){
        Pessoa p = new Pessoa("1", "duda", "F");
        Pessoa pessoaEsperada = new Pessoa("1", "duda", "F");
        Assert.assertEquals(pessoaEsperada, p);
    }
}
