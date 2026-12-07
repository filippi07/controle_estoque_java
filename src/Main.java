import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Produto produto = null;
        int op1;
        int op2;
        int op3;

        do {
        System.out.println("[1]-Cadastrar produto");
        System.out.println("[2]-Alterar informaçoes ");
        System.out.println("[3]-Vizualizar estoque");
        System.out.println("[4]-");
        System.out.println("[5]-Sair");
        op1 = sc.nextInt();
            switch (op1) {
                case 1:
                    System.out.println("digite o numero de produtos que deseja cadastrar");
                    System.out.println("caso digite 0 saira desta tela");
                    int num = sc.nextInt();
                    if (num == 0) {
                        break;
                    } else {
                        //por enquanto nao sei como fazer um arrey list dinamico para ter varios produtos
                        System.out.println("nome: ");
                        String nome = sc.next();
                        System.out.println("preco: ");
                        double preco = sc.nextDouble();
                        System.out.println("quantidade: ");
                        int qtd = sc.nextInt();
                        System.out.println("descricao: ");
                        String descricao = sc.next();
                        produto = new Produto(nome, descricao, qtd, preco);
                        System.out.println("\n");
                    }
                    break;
                case 2:
                    do{
                    System.out.println("\tvenda ou alteracao");
                    System.out.println("[1]-venda");
                    System.out.println("[2]-alteraçao");
                    System.out.println("[3]-sair");
                    op2 = sc.nextInt();
                        switch(op2){
                            case 1: //vendas
                                System.out.println("quantidade vendida: ");
                                int qtd = sc.nextInt();
                                if(produto != null){
                                    produto.vendas(qtd);
                                }
                                System.out.println("estoque atualizado\n");
                                break;
                            case 2: //alteração
                                System.out.println("digite o id do produtos que deseja alterar informaçoes");
                                System.out.println("caso digite 0 saira desta tela");
                                int id = sc.nextInt();
                                if (id == 0) {
                                    break;
                                }else{
                                    do{
                                        System.out.println("\tqual item quer quer alterar?");
                                        System.out.println("[1]-Nome");
                                        System.out.println("[2]-Descricao");
                                        System.out.println("[3]-Preco");
                                        System.out.println("[4]-sair");
                                        op3 = sc.nextInt();
                                            switch(op3){
                                                case 1:
                                                    System.out.println("digite o novo nome do produto");
                                                    produto.setNome(sc.next());
                                                    break;
                                                case 2:
                                                    System.out.println("digite a nova descricao do produto");
                                                    produto.setDescricao(sc.next());
                                                    break;
                                                case 3:
                                                    System.out.println("digite a porcentagem de desconto");
                                                    int desconto = sc.nextInt();
                                                    produto.setPreco(produto.calcularDesconto(desconto));
                                                    System.out.println("novo preco " + produto.getPreco());
                                                    break;
                                            }
                                    }while(op3 != 4);
                                }
                                break;
                        }
                    }while(op2 != 3);
                    break;
                case 3:
                    System.out.println(produto + "\n");
                    break;
                case 4:
                    //
                    break;
            }
        }while(op1 != 5);
    }
}