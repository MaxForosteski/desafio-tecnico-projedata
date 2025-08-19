package com.projedata.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Funcionario extends Pessoa {
    private BigDecimal salario;
    private String funcao;

    private Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    @Override
    public String toString() {
        return getNome() + "  " + getDataNascimento() + "  " + getSalario() + "  " + getFuncao();
    }

    public static Builder builder(){
        return new Builder();
    }

    public static class Builder{
        private String nome, funcao;
        private LocalDate dataNascimento;
        private BigDecimal salario;

        public Builder nome(String nome){
            this.nome = nome;
            return this;
        }

        public Builder funcao(String funcao){
            this.funcao = funcao;
            return this;
        }

        public Builder dataNascimento(int ano, int mes, int dia){
            this.dataNascimento = LocalDate.of(ano, mes, dia);
            return this;
        }

        public Builder salario(String salario){
            this.salario = new BigDecimal(salario);
            return this;
        }

        public Funcionario build(){
            return new Funcionario(nome, dataNascimento, salario, funcao);
        }
    }
}
