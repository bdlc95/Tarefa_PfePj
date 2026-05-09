package br.com.brunodelima;

import java.time.LocalDate;

/**
 * Classe principal para testar a hierarquia de Pessoa.
 */
public class Main {

    public static void main(String[] args) {

        // ── Criando uma Pessoa Física ──────────────────────────────────────────
        PessoaFisica pf = new PessoaFisica(
                "Bruce Wayne",
                "bruce@wayne.com",
                "(11) 99999-0001",
                "123.456.789-00",
                LocalDate.of(1990, 3, 15)
        );

        // ── Criando uma Pessoa Jurídica ────────────────────────────────────────
        PessoaJuridica pj = new PessoaJuridica(
                "Wayne Enterprises",
                "contato@wayneenterprises.com",
                "(11) 3000-0001",
                "12.345.678/0001-99",
                "Wayne Enterprises Ltda.",
                "Wayne Corp"
        );

        // ── Exibindo os dados ──────────────────────────────────────────────────
        System.out.println("=== PESSOA FÍSICA ===");
        System.out.println(pf);
        System.out.println("Identificação: " + pf.getIdentificacao());
        System.out.println("Idade: " + pf.getIdade() + " anos");

        System.out.println();

        System.out.println("=== PESSOA JURÍDICA ===");
        System.out.println(pj);
        System.out.println("Identificação: " + pj.getIdentificacao());

        System.out.println();

        // ── Polimorfismo: tratando ambos como Pessoa ───────────────────────────
        System.out.println("=== POLIMORFISMO (lista de Pessoa) ===");
        Pessoa[] pessoas = { pf, pj };

        for (Pessoa p : pessoas) {
            System.out.println("Nome: " + p.getNome() + " → " + p.getIdentificacao());
        }
    }
}
