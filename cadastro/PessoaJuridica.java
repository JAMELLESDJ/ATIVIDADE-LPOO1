package cadastro;

public class PessoaJuridica extends Pessoa {
    private String CNPJ;

    public PessoaJuridica() {}

    public PessoaJuridica(String nome, int idade, String endereco, String CNPJ) {
        super(nome, idade, endereco);
        this.CNPJ = CNPJ;
    }

    public String getCNPJ() {
        return CNPJ;
    }

    public void setCNPJ(String CNPJ) {
        this.CNPJ = CNPJ;
    }

    @Override
    public void showData() {
        System.out.println(getNome() + " – " + getIdade() + " anos – "
                + getEndereco() + " – CNPJ: " + CNPJ);
    }
}
