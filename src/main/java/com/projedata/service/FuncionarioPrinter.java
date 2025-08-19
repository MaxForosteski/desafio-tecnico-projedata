package com.projedata.service;

import com.projedata.model.Funcionario;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

public final class FuncionarioPrinter {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final NumberFormat SALARIO_FORMATTER = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    private FuncionarioPrinter() {}

    /**
     * Imprime uma lista de funcionários em formato de tabela no console.
     * @param funcionarioList A lista de funcionários a ser impressa.
     */
    public static void printTable(List<Funcionario> funcionarioList, String title) {
        System.out.println("\n---" + title + "---");

        System.out.printf("%-15s | %-15s | %-18s | %-15s%n", "Nome", "Data Nascimento", "Salário", "Função");
        System.out.println(new String(new char[70]).replace("\0", "-"));

        for (Funcionario f : funcionarioList) {
            String formattedDate = f.getDataNascimento().format(DATE_TIME_FORMATTER);
            String formattedSalario = SALARIO_FORMATTER.format(f.getSalario());

            System.out.printf("%-15s | %-15s | %-18s | %-15s%n",
                    f.getNome(),
                    formattedDate,
                    formattedSalario,
                    f.getFuncao());
        }
    }

    /**
     * Imprime uma lista de funcionarios agrupados por funcao
     * @param groupedFuncionario Map contendo os funcionarios agrupados
     */
    public static void printFuncionariosGroupByFuncao(Map<String, List<Funcionario>> groupedFuncionario){
        for (Map.Entry<String, List<Funcionario>> entry : groupedFuncionario.entrySet()) {
            System.out.println("\nFunção: " + entry.getKey());

            String title = "Colaboradores nesta função";
            printTable(entry.getValue(), title);
        }
    }

    /**
     * Imprime o nome e a idade do funcionário mais velho.
     * @param funcionarioOpt Optional contendo o funcionário encontrado.
     */
    public static void printOlderFuncionario(Optional<Funcionario> funcionarioOpt) {
        System.out.println("\n--- 3.9: FUNCIONÁRIO COM MAIOR IDADE ---");

        funcionarioOpt.ifPresentOrElse(
                // Ação a ser executada se o Optional contiver um valor
                funcionario -> System.out.printf("Nome: %s, Idade: %d%n",
                        funcionario.getNome(),
                        funcionario.getAge()),

                () -> System.out.println("Não foi possível encontrar o funcionário (lista vazia?).")
        );
    }

    /**
     * Imprime o total da soma dos salários
     * @param totalSalario soma total dos salários
     */
    public static void printSalarioTotal(BigDecimal totalSalario){
        System.out.println("\n--- 3.11: TOTAL DOS SALÁRIOS ---");
        System.out.println("O valor total da folha salarial é: " + SALARIO_FORMATTER.format(totalSalario));
    }

    /**
     * Imprime quantos salários mínimos cada funcionário ganha
     * @param salariosMinimosMap O Map contendo cada funcionário e seu respectivo valor em salários mínimos.
     */
    public static void PrintSalariosMinimos(Map<Funcionario, BigDecimal> salariosMinimosMap) {
        System.out.println("\n--- 3.12: QUANTIDADE DE SALÁRIOS MÍNIMOS POR FUNCIONÁRIO ---");

        DecimalFormat df = new DecimalFormat("#,##0.00");

        for (Map.Entry<Funcionario, BigDecimal> entry : salariosMinimosMap.entrySet()) {
            Funcionario funcionario = entry.getKey();
            BigDecimal quantity = entry.getValue();
            System.out.printf("Funcionário: %-15s | Ganha: %s salários mínimos%n",
                    funcionario.getNome(),
                    df.format(quantity));
        }
    }
}
