package cadastro;

public class PessoaFisica extends Pessoa {
    private String CPF;

    public PessoaFisica() {}

    public PessoaFisica(String nome, int idade, String endereco, String CPF) {
        super(nome, idade, endereco);
        this.CPF = CPF;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    @Override
    public void showData() {
        System.out.println(getNome() + " – " + getIdade() + " anos – "
                + getEndereco() + " – CPF: " + CPF);
    }
}
