package Exercicio2;

import java.util.ArrayList;
import java.util.List;


public class Funcionario extends Pessoa {
    private int matricula;
    private String placaVeiculo;
    private List<Dependente> dependentes = new ArrayList<>();

    public Funcionario(String nome, int matricula, String placaVeiculo) {
        super(nome);
        this.matricula = matricula;
        this.placaVeiculo = placaVeiculo;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getPlacaVeiculo() {
        return placaVeiculo;
    }

    public void adicionarDependente(Dependente d) {
        dependentes.add(d);
    }

    public List<Dependente> getDependentes() {
        return dependentes;
    }

    @Override
    public boolean contatar() {
        System.out.println("Contato realizado com o funcionário: " + getNome());
        return true;
    }


    public boolean verificarVeiculo(Automovel automovel) {
        if (automovel == null) {
            System.out.println("Automóvel inválido.");
            return false;
        }

        boolean corresponde = automovel.getPlaca().equalsIgnoreCase(this.placaVeiculo);

        if (corresponde) {
            System.out.println("Veículo verificado: pertence ao funcionário.");
        } else {
            System.out.println("Veículo NÃO pertence ao funcionário.");
        }

        return corresponde;
    }

}


