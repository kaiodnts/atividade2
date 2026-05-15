public class PessoaJuridica extends Pessoa {

    private final String cnpj;
    private final String razaoSocial;

    public PessoaJuridica(String nome, String endereco, String telefone,
                          String cnpj, String razaoSocial) {

        super(nome, endereco, telefone);

        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
    }

    @Override
    public void exibirDados() {

        super.exibirDados();

        System.out.println("CNPJ: " + cnpj);
        System.out.println("Razão Social: " + razaoSocial);
    }
}