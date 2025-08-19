package com.projedata.service;

import com.projedata.model.Funcionario;
import com.projedata.model.Pessoa;

import javax.swing.text.html.Option;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

public class FuncionarioService {

    /**
     * Aplica um aumento salarial a uma lista de funcionários.
     * @param funcionarioList A lista de funcionários a ser atualizada.
     * @param percentage O percentual de aumento (ex: 0.10 para 10%).
     */
    public void applyIncrease(List<Funcionario> funcionarioList, BigDecimal percentage) {
        for (Funcionario f : funcionarioList) {
            BigDecimal increase = f.getSalario().multiply(percentage);

            int newScale = 2;
            f.setSalario(f.getSalario().add(increase).setScale(newScale, RoundingMode.HALF_UP));
        }
    }

    /**
     *
     * @param funcionarioList
     * @return
     */
    public Map<String, List<Funcionario>> groupByFuncao(List<Funcionario> funcionarioList){
        return funcionarioList.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
    }

    /**
     * Filtra uma lista de funcionários, retornando apenas aqueles que fazem aniversário
     * nos meses especificados.
     *
     * @param funcionarioList A lista completa de funcionários.
     * @param month Um array de inteiros representando os meses (1-12).
     * @return Uma nova lista contendo apenas os aniversariantes.
     */
    public List<Funcionario> filterBirthdayByMonth(List<Funcionario> funcionarioList, int... month){
        Set<Integer> monthSet = Arrays.stream(month).boxed().collect(Collectors.toSet());

        return funcionarioList.stream()
                .filter(funcionario -> {
                    int BirthdayMonth = funcionario.getDataNascimento().getMonthValue();
                    return monthSet.contains(BirthdayMonth);
                })
                .collect(Collectors.toList());
    }

    /**
     * Encontra o funcionário mais velho
     * @return funcionario mais velho
     */
    public Optional<Funcionario> findOlderFuncionario(List<Funcionario> funcionarioList){
        if(funcionarioList == null || funcionarioList.isEmpty()){
            return Optional.empty();
        }

        return funcionarioList.stream()
                .min(Comparator.comparing(Pessoa::getDataNascimento));
    }

    /**
     * Ordena a list a lista por ordem alfabetica
     * @param funcionarioList lista de funcionarios
     * @return Lista de Funcionarios Ordenada em ordem alfabética
     */
    public List<Funcionario> orderByAlphabeticalOrder(List<Funcionario> funcionarioList){
        return funcionarioList.stream()
                .sorted(Comparator.comparing(Pessoa::getNome))
                .collect(Collectors.toList());
    }

    /**
     * Calcula o total da soma dos salarios de uma lista de funcionarios
     * @param funcionarioList lista de funcionarios
     * @return BigDecimal representando o total dos salários
     */
    public BigDecimal calculateSalarioTotal(List<Funcionario> funcionarioList){
        return funcionarioList.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Calcula para cada funcionário quantos salários mínimos ele ganha.
     * @param funcionarioList A lista de funcionários.
     * @param salarioMinimo O valor do salário mínimo para o cálculo.
     * @return um Map onde a chave é o Funcionario e o valor é a quantidade de salários mínimos.
     */
    public Map<Funcionario, BigDecimal> calculateSalariosMinimosPerFuncionario(List<Funcionario> funcionarioList, BigDecimal salarioMinimo) {
        return funcionarioList.stream()
                .collect(Collectors.toMap(
                        funcionario -> funcionario,
                        funcionario -> funcionario.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP)
                ));
    }
}
