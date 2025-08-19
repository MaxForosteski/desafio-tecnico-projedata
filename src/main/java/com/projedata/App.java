package com.projedata;

import com.projedata.model.Funcionario;
import com.projedata.service.FuncionarioFactory;
import com.projedata.service.FuncionarioPrinter;
import com.projedata.service.FuncionarioService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class App
{
    public static void main( String[] args )
    {
        FuncionarioService funcionarioService = new FuncionarioService();
        final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");

        System.out.println("Criando lista de funcionarios...");
        List<Funcionario> funcionarioList = FuncionarioFactory.createFuncionarioList();

        System.out.println("Excluindo o funcionario João...");
        funcionarioList.removeIf(funcionario ->  funcionario.getNome().equals("João"));

        String title = "Funcionarios";
        FuncionarioPrinter.printTable(funcionarioList, title);

        System.out.println("Aplicando aumento aos funcionarios de 10%...");
        BigDecimal percentage = new BigDecimal("0.10");
        funcionarioService.applyIncrease(funcionarioList, percentage);
        FuncionarioPrinter.printTable(funcionarioList, title);

        System.out.println("Agrupando funcionarios por função...");
        Map<String, List<Funcionario>> groupedFuncionarios = funcionarioService.groupByFuncao(funcionarioList);
        FuncionarioPrinter.printFuncionariosGroupByFuncao(groupedFuncionarios);

        System.out.println("Filtrando aniversariantes do mes 10 e 12...");
        int[] monthList = new int[]{10,12};
        List<Funcionario> birthdayList = funcionarioService.filterBirthdayByMonth(funcionarioList,monthList);
        title = "Aniversáriantes do mes 10 e 12";
        FuncionarioPrinter.printTable(birthdayList, title);

        System.out.println("Procurando funcionário mais velho...");
        Optional<Funcionario> funcionarioOpt = funcionarioService.findOlderFuncionario(funcionarioList);
        FuncionarioPrinter.printOlderFuncionario(funcionarioOpt);

        System.out.println("Ordenando por ordem alfabética...");
        List<Funcionario> funcionarioListOrderedByAlpha = funcionarioService.orderByAlphabeticalOrder(funcionarioList);
        title = "Lista de funcionários em ordem alfabética";
        FuncionarioPrinter.printTable(funcionarioListOrderedByAlpha, title);

        System.out.println("Somando o total dos salários...");
        BigDecimal totalSalario = funcionarioService.calculateSalarioTotal(funcionarioList);
        FuncionarioPrinter.printSalarioTotal(totalSalario);

        System.out.println("Estimando a quantidade de salários minimos por funcionário");
        Map<Funcionario, BigDecimal> salariosMinimosMap = funcionarioService.calculateSalariosMinimosPerFuncionario(funcionarioList, SALARIO_MINIMO);
        FuncionarioPrinter.PrintSalariosMinimos(salariosMinimosMap);


    }
}
