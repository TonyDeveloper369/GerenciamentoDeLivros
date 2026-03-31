import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

//        ArrayList<String> teste = new ArrayList<>();
//        Scanner sc = new Scanner(System.in);
//
//        String nomeUsuario = sc.next();
//
//        teste.add(nomeUsuario);
//        teste.add(0, "nomeTeste");
//        teste.add("Fernanda");
//        teste.add("Diego");
//        teste.add("Romulo");
//        teste.add("Neymar");
//
//        System.out.println(teste.size());
//
//        teste.remove("Neymar");
//        teste.remove(0);
//
//        System.out.println(teste.size());
//
//        for (String nomes : teste){
//            System.out.println(nomes);
//        }
//
//        if (teste.contains("Fernanda")){
//            System.out.println("O nome está presente na lista!");
//
//            teste.remove("Fernanda");
//        } else {
//            System.out.println("o nome não está presente na lista! ");
//        }
//
//        for (String nomes : teste){
//            System.out.println(nomes);
//        }
//
//        System.out.println("você quer remover todos os valores da lista ?");
//        String opcaoUsuario = sc.next();
//
//        if (opcaoUsuario.equals("sim")){
//            teste.clear();
//
//            System.out.println("Lista resetada com sucesso: " + teste.size());
//
//            for (String nomes : teste){
//                System.out.println(nomes);
//            }
//        }
        Scanner input = new Scanner(System.in);

        GerenciadorLivros glivros = new GerenciadorLivros();

        boolean continuarRodando = true;


        do {
            System.out.println("Bem vindo ao sistema de gerenciamento de livros: ");
            System.out.println("[1] - CADASTRAR LIVROS");
            System.out.println("[2] - LISTAR LIVROS");
            System.out.println("[3] - ATUALIZAR LIVRO");
            System.out.println("[4] - DELETAR LIVRO");
            System.out.println("[0] - SAIR DO PROGRAMA");

            System.out.println("Informe uma opcao do menu: ");
            int opcaoUsuario = input.nextInt();

            switch (opcaoUsuario){
                case 1:
                    input.nextLine();
                    System.out.println("Bem vindo ao cadastro de livros: ");
                    System.out.println("informe o nome livros: ");
                    String nomeLivros = input.nextLine();

                    glivros.CadastrarLivro(nomeLivros);
                    break;
                case 2:
                    input.nextLine();
                    System.out.println("LIVROS LISTADOS ABAIXO:  ");
                    System.out.println();
                    glivros.ListarLivro();
                    break;
                case 3:
                    glivros.ListarLivro();
                    System.out.println("QUAL LIVROS DESEJA ATUALIZA DIGITE ABAIXO:  ");
                    int indice = input.nextInt();
                    input.nextLine();

                    System.out.println("Informe o novo nome do livro:  ");
                    String novoNome = input.nextLine();

                    glivros.AtualizarLivro(indice - 1, novoNome);
                    break;

                case 4:
                    glivros.ListarLivro();
                    input.nextLine();
                    glivros.ListarLivro();
                    System.out.println("Informe qual livro voce deseja Excluir:  ");
                    String nomeLivro = input.nextLine();


                    glivros.DeletarLivro(nomeLivro);

                    System.out.println("===== Livro deletado com sucesso ======");
                    break;

                case 0:

                    continuarRodando = false;

                    System.out.println("Programa finalizado. Obrigado por Utilizar.");

            }
        }while (continuarRodando);
    }
}
