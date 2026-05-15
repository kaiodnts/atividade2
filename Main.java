public class Main {

    public static void main(String[] args) {

        PessoaFisica pf = new PessoaFisica(
                "João Silva",
                "Rua A",
                "99999-9999",
                "123.456.789-00",
                "01/01/1990"
        );

        PessoaJuridica pj = new PessoaJuridica(
                "Empresa X",
                "Av. Central",
                "88888-8888",
                "12.345.678/0001-99",
                "Empresa X LTDA"
        );

        pf.exibirDados();

        System.out.println();

        pj.exibirDados();
    }
}