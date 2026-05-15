public class PessoaFisica extends Pessoa {

    private final String cpf;
    private final String dataNascimento;

    public PessoaFisica(String nome, String endereco, String telefone,
                        String cpf, String dataNascimento) {

        super(nome, endereco, telefone);

        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    @Override
    public void exibirDados() {

        super.exibirDados();

        System.out.println("CPF: " + cpf);
        System.out.println("Data de Nascimento: " + dataNascimento);
    }
}