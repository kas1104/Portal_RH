package InterfacesOpcoes;
import bancoDeUsuarios.BancoDeUsuarios;
import bancoDeUsuarios.RegistroPonto;

import java.security.Key;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class PaginaInterfaces {
    public static void paginaInicial(BancoDeUsuarios bancoObjeto, RegistroPonto registroObjeto) {
        Scanner sc = new Scanner(System.in);
        boolean verifica = true;

        System.out.println("###################################Bem-Vindo a empresa Human Resources###################################");

        do {
            try {
                System.out.println("\nDeseja realizar qual das seguintes opções abaixo:" +
                        "\n1-Criar um novo usuario na empresa" +
                        "\n2-Registrar Horarios dos pontos dos empregados" +
                        "\n3-Exibir Funcionarios!" +
                        "\n4-Ver os pontos!" +
                        "\n5-Sair");
                int decidir = sc.nextInt();

                switch (decidir) {
                    case 1:
                        cadastrarUsuario(sc, bancoObjeto, registroObjeto);
                        break;
                    case 2:
                        registrarPonto(sc, registroObjeto, bancoObjeto);
                        break;
                    case 3:
                        exibirFuncionarios(bancoObjeto);
                        break;
                    case 4:
                        exibirPontoFuncionarios(bancoObjeto, registroObjeto);
                        break;
                    case 5:
                        System.exit(0);
                    default:
                        System.out.println("Digite um valor valido!!");
                        break;
                }

            } catch (Exception excecaoValida) {
                System.out.println("Digite um valor valido!!" + excecaoValida.getMessage());
                sc.nextLine();
            }

        } while (verifica);

        sc.close();
    }

    public static void exibirPontoFuncionarios(BancoDeUsuarios bancoObjeto, RegistroPonto registroPonto) {

    }

    public static void cadastrarUsuario(Scanner sc, BancoDeUsuarios bancoObjeto, RegistroPonto registroObjeto) {

        //Estrutura for que adiciona sempre um novo usuario
        for (int x = 0; x < bancoObjeto.getListaFuncionarios().size() + 1; x++) {

            //Verificar se o que o usuario está digitando dos cargos é valido
            List<String> cargoF = Arrays.asList("gerente", "coordenador", "analista", "assistente", "estagiario");

            sc.nextLine();
            System.out.println("Digite o cargo do Funcionário: Gerente, Coordenador, Analista, Assistente ou Estagiario");
            String cargo = sc.nextLine();

            //Se ele possuir algum destes cargos executa
            if (cargoF.stream().anyMatch(cargo.toLowerCase()::contains)) {

                System.out.println("\nDigite o nome do Funcionário: ");
                String nomeFuncionario = sc.nextLine();

                System.out.println("\nDigite a ID do funcionario: ");
                Integer id = sc.nextInt();

                bancoObjeto.setIdFuncionario(id, nomeFuncionario);

                bancoObjeto.setListaFuncionarios(cargo.toUpperCase(), nomeFuncionario);

                paginaInicial(bancoObjeto, registroObjeto);
            }
            //If Acaba aqui
            else {
                System.out.println("Digite um valor valido!!!");
            }

            //FOR termina aqui
        }
    }

    public static void registrarPonto(Scanner sc, RegistroPonto registroObjeto, BancoDeUsuarios bancoObjeto){
        LocalTime pontoFuncionario = LocalTime.now();

        //Estrutura for que serve para registrar o ponto
        for (int x = 0; x < bancoObjeto.getListaFuncionarios().size() + 1; x++) {
            for(Map.Entry<String, String> exibirPonto : bancoObjeto.getListaFuncionarios().entrySet()) {

                System.out.println("Digite a id do Funcionário:");
                int id = sc.nextInt();

                //Se o id existir ele retorna o parametro abaixo
                if (bancoObjeto.getIdFuncionario().entrySet().contains(id)) {

                    registroObjeto.setPontoFuncionario(exibirPonto.getValue(), pontoFuncionario);

                    paginaInicial(bancoObjeto, registroObjeto);
                }
                //If Acaba aqui
                else {
                    System.out.println("Digite um valor valido!!!");
                }
                //For do Map termina aqui
            }
            //FOR termina aqui
        }
    }

    public static void exibirFuncionarios(BancoDeUsuarios bancoObjeto) {

        for (Map.Entry<String, String> ExibirLista : bancoObjeto.getListaFuncionarios().entrySet()) {
            for(Map.Entry<Integer, String> idExibir : bancoObjeto.getIdFuncionario().entrySet()) {
                System.out.println(" ID: " + idExibir.getKey() + "|| Cargo: " + ExibirLista.getKey() + "|| Nome: " + ExibirLista.getValue());

                System.out.println();
            }
        }
    }
}




