package br.com.brunodelima;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

/**
 * Classe concreta que representa uma Pessoa Física.
 * Herda os atributos comuns de Pessoa e adiciona atributos específicos.
 */
public class PessoaFisica extends Pessoa {

    // ─── Atributos específicos ────────────────────────────────────────────────
    private String    cpf;
    private LocalDate dataNascimento;

    // ─── Construtor ───────────────────────────────────────────────────────────
    public PessoaFisica(String nome,
                        String email,
                        String telefone,
                        String cpf,
                        LocalDate dataNascimento) {
        super(nome, email, telefone);   // chama o construtor da classe abstrata
        this.cpf            = cpf;
        this.dataNascimento = dataNascimento;
    }

    // ─── Método abstrato implementado ─────────────────────────────────────────
    @Override
    public String getIdentificacao() {
        return String.format("CPF: %s", cpf);
    }

    // ─── Método auxiliar ──────────────────────────────────────────────────────
    /** Calcula a idade com base na data de nascimento. */
    public int getIdade() {
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    // ─── Getters e Setters ────────────────────────────────────────────────────
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    // ─── toString ─────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("[Pessoa Física] %s | CPF: %s | Nascimento: %s | Idade: %d anos",
                super.toString(),
                cpf,
                dataNascimento.format(fmt),
                getIdade());
    }
}
