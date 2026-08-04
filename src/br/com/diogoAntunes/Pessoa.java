package br.com.diogoAntunes;

import java.util.Objects;

public class Pessoa {
    String id;
    String nome;
    String sexo;

    public Pessoa(String id, String nome, String sexo){
        this.id = id;
        this.nome = nome;
        this.sexo = sexo;
    }

    public Pessoa() {

    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getSexo() {
        return sexo;
    }
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pessoa pessoa = (Pessoa) o;
        return Objects.equals(id, pessoa.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
