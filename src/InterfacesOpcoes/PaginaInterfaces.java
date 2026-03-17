package InterfacesOpcoes;
import bancoDeUsuarios.BancoDeUsuarios;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class PaginaInterfaces {
    public static void paginaInicial(BancoDeUsuarios bancoObjeto){
        Scanner sc = new Scanner(System.in);
        boolean verifica = true;

        System.out.println("###################################Bem-Vindo a empresa Human Resources###################################");

        do {
            try {
                System.out.println("\nDeseja realizar qual das seguintes opções abaixo:" +
                        "\n1-Criar um novo usuario na empresa" +
                        "\n2-Registrar Horarios dos pontos dos empregados" +
                        "\n3-Exibir Funcionarios!" +
                        "\n4-Sair");
                int decidir = sc.nextInt();

                switch (decidir) {
                    case 1:
                        cadastrarUsuario(sc);
                        break;
                    case 2:
                        break;
                    case 3:
                        exibirFuncionarios(bancoObjeto);
                        break;
                    case 4:
                        System.exit(0);
                    default:
                        System.out.println("Digite um valor valido!!");
                        break;
                }

            }
            catch(Exception excecaoValida){
                System.out.println("Digite um valor valido!!" + excecaoValida.getMessage());
                sc.nextLine();
            }

        }while(verifica);

        sc.close();
    }

    public static void cadastrarUsuario(Scanner sc){

        //Verificar se o que o usuario está digitando dos cargos é valido
        List<String> cargoF = Arrays.asList("gerente", "coordenador", "analista", "assistente", "estagiario");

        sc.nextLine();
            System.out.println("Digite o cargo do Funcionário: Gerente, Coordenador, Analista, Assistente ou Estagiario");
            String cargo = sc.nextLine();

            //Se ele possuir algum destes cargos executa
            if (cargoF.stream().anyMatch(cargo.toLowerCase()::contains)) {

                System.out.println("\nDigite o nome do Funcionário: ");
                String nomeFuncionario = sc.nextLine();

               BancoDeUsuarios bancoObjeto = new BancoDeUsuarios(cargo.toUpperCase(), nomeFuncionario);

                paginaInicial(bancoObjeto);
            }
            //If Acaba aqui
            else {
                System.out.println("Digite um valor valido!!!");
            }

    }

    public static void exibirFuncionarios(BancoDeUsuarios bancoObjeto){
        for (Map.Entry<String, String> ExbibirLista : bancoObjeto.getListaFuncionarios().entrySet()) {
            System.out.println(ExbibirLista.getKey() + " " + ExbibirLista.getValue());
        }

    }
}

