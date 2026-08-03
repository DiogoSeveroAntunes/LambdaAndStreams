import br.com.diogoAntunes.Pessoa;

import javax.swing.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {


    public static void main(String[] args) {
    List<Pessoa> pessoas = Arrays.asList(
    new Pessoa("1","Maria","Feminino"),
    new Pessoa("2","Fernanda","Feminino"),
    new Pessoa("3","Gabriel","Masculino"),
    new Pessoa("4","André","Masculino"),
    new Pessoa("5","Andreia","Feminino")
);
    List<String> nomesFemininos = pessoas.stream()
            .filter(s -> s.getSexo().equals("Feminino"))
            .map(Pessoa::getNome)
            .toList();
    Imprimir(nomesFemininos);
    }
    public static <T> void Imprimir(T t){
        System.out.println(t);
    }
}