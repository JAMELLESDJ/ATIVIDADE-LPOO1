package cadastro;

public class Main {
    public static void main(String[] args) {

        PessoaFisica pf = new PessoaFisica("Joao", 66, "Serrolandia", "22665988-05");
        PessoaJuridica pj = new PessoaJuridica("Empresa Xport", 555, "Sao Paulo", "40.333.453/0001-10");

        pf.showData();
        pj.showData();
    }
}