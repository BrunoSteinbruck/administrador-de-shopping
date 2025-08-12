public class Principal {
    public static void main(String[] args) {
        Loja loja = null;
        Produto produto = null;
        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("(1) Criar uma loja");
            System.out.println("(2) Criar um produto");
            System.out.println("(3) Sair");
            opcao = Teclado.leInt("Digite a opção desejada: ");

            switch (opcao) {
                case 1:
                    String nomeLoja = Teclado.leString("Nome da loja: ");
                    int quantidadeFuncionarios = Teclado.leInt("Quantidade de funcionários: ");
                    double salarioBase = Teclado.leDouble("Salário base dos funcionários: ");
                    String nomeRua = Teclado.leString("Nome da rua: ");
                    String cidade = Teclado.leString("Cidade: ");
                    String estado = Teclado.leString("Estado: ");
                    String pais = Teclado.leString("País: ");
                    String cep = Teclado.leString("CEP: ");
                    String numero = Teclado.leString("Número: ");
                    String complemento = Teclado.leString("Complemento: ");
                    int dia = Teclado.leInt("Dia de fundação: ");
                    int mes = Teclado.leInt("Mês de fundação: ");
                    int ano = Teclado.leInt("Ano de fundação: ");
                    int quantidadeMaximaProdutos = Teclado.leInt("Quantidade máxima de produtos: ");

                    Endereco endereco = new Endereco(nomeRua, cidade, estado, pais, cep, numero, complemento);
                    Data dataFundacao = new Data(dia, mes, ano);
                    loja = new Loja(nomeLoja, quantidadeFuncionarios, salarioBase, endereco, dataFundacao, quantidadeMaximaProdutos);

                    System.out.println("Loja criada com sucesso!");
                    break;

                case 2:
                    String nomeProduto = Teclado.leString("Nome do produto: ");
                    double preco = Teclado.leDouble("Preço do produto: ");
                    dia = Teclado.leInt("Dia de validade: ");
                    mes = Teclado.leInt("Mês de validade: ");
                    ano = Teclado.leInt("Ano de validade: ");
                    Data dataValidade = new Data(dia, mes, ano);
                    produto = new Produto(nomeProduto, preco, dataValidade);

                    System.out.println("Produto criado com sucesso!");
                    break;

                case 3:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida");
                    break;
            }
            if (produto != null && loja != null) {
                Data dataReferencia = new Data(20, 10, 2023);
                if (produto.estaVencido(dataReferencia)) {
                    System.out.println("PRODUTO VENCIDO");
                } else {
                    System.out.println("PRODUTO NÃO VENCIDO");
                }

                System.out.println("\nInformações da Loja:");
                System.out.println(loja);
            }
        } while (opcao != 3);
    }
}
