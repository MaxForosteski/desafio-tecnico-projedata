package com.projedata.service;

import com.projedata.model.Funcionario;

import java.util.ArrayList;
import java.util.List;

import static com.projedata.model.Funcionario.builder;

public final class FuncionarioFactory {

    private FuncionarioFactory() {

    }

    /**
     * Cria e retorna uma lista de funcionários pré-definida
     * @return lista de Funcionario
     */
    public static List<Funcionario> createFuncionarioList() {
        List<Funcionario> funcionarioList = new ArrayList<Funcionario>();

        funcionarioList.add(builder()
                .nome("Maria")
                .dataNascimento(2000, 10, 18)
                .salario("2009.44")
                .funcao("Operador")
                .build());

        funcionarioList.add(builder()
                .nome("João")
                .dataNascimento(1990, 5, 12)
                .salario("2284.38")
                .funcao("Operador")
                .build());

        funcionarioList.add(builder()
                .nome("Caio")
                .dataNascimento(1961, 5, 2)
                .salario("9836.14")
                .funcao("Coordenador")
                .build());

        funcionarioList.add(builder()
                .nome("Miguel")
                .dataNascimento(1988, 10, 14)
                .salario("19119.88")
                .funcao("Diretor")
                .build());

        funcionarioList.add(builder()
                .nome("Alice")
                .dataNascimento(1995, 1, 5)
                .salario("2234.68")
                .funcao("Recepcionista")
                .build());

        funcionarioList.add(builder()
                .nome("Heitor")
                .dataNascimento(1999, 11, 19)
                .salario("1582.72")
                .funcao("Operador")
                .build());

        funcionarioList.add(builder()
                .nome("Arthur")
                .dataNascimento(1993, 3, 31)
                .salario("4071.84")
                .funcao("Contador")
                .build());

        funcionarioList.add(builder()
                .nome("Laura")
                .dataNascimento(1994, 7, 8)
                .salario("3017.45")
                .funcao("Gerente")
                .build());

        funcionarioList.add(builder()
                .nome("Heloísa")
                .dataNascimento(2003, 5, 24)
                .salario("1606.85")
                .funcao("Eletricista")
                .build());

        funcionarioList.add(builder()
                .nome("Helena")
                .dataNascimento(1996, 9, 2)
                .salario("2799.93")
                .funcao("Gerente")
                .build());

        return funcionarioList;
    }
}
