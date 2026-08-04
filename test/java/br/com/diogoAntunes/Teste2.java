package br.com.diogoAntunes;

import org.junit.Assert;
import org.junit.Test;

public class Teste2 {
    @Test
    public void testeclassePessoa(){
    Pessoa pessoa = new Pessoa();
    pessoa.setId("1");
    pessoa.setNome("duda");
    pessoa.setSexo("F");

    Assert.assertEquals("1", pessoa.getId());
    Assert.assertEquals("duda", pessoa.getNome());
    Assert.assertEquals("F", pessoa.getSexo());

    }
}
