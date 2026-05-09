package br.com.brunodelima;

/**
 * Classe concreta que representa uma Pessoa Jurídica.
 * Herda os atributos comuns de Pessoa e adiciona atributos específicos.
 */
public class PessoaJuridica extends Pessoa {

    // ─── Atributos específicos ────────────────────────────────────────────────
    private String cnpj;
    private String razaoSocial;
    private String nomeFantasia;

    // ─── Construtor ───────────────────────────────────────────────────────────
    public PessoaJuridica(String nome,
                          String email,
                          String telefone,
                          String cnpj,
                          String razaoSocial,
                          String nomeFantasia) {
        super(nome, email, telefone);   // chama o construtor da classe abstrata
        this.cnpj         = cnpj;
        this.razaoSocial  = razaoSocial;
        this.nomeFantasia = nomeFantasia;
    }

    // ─── Método abstrato implementado ─────────────────────────────────────────
    @Override
    public String getIdentificacao() {
        return String.format("CNPJ: %s", cnpj);
    }

    // ─── Getters e Setters ────────────────────────────────────────────────────
    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    // ─── toString ─────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format("[Pessoa Jurídica] %s | CNPJ: %s | Razão Social: %s | Nome Fantasia: %s",
                super.toString(),
                cnpj,
                razaoSocial,
                nomeFantasia);
    }
}
