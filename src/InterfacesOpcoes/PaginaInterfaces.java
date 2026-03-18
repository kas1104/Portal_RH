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

    public static void registrarPonto(Scanner sc, RegistroPonto registroObjeto, BancoDeUsuarios bancoObjeto) {
        LocalTime pontoFuncionario = LocalTime.now().withNano(0);

        System.out.println("Digite a id do Funcionário:");
        int id = sc.nextInt();

        for (Map.Entry<Integer, String> exibirPonto : bancoObjeto.getIdFuncionario().entrySet()) {

            for(Map.Entry<String, String> verificarPontofuncionario : bancoObjeto.getListaFuncionarios().entrySet()) {
                //Se o id existir ele retorna o parametro abaixo
                if ((verificarPontofuncionario.getKey().equalsIgnoreCase("gerente") || verificarPontofuncionario.getKey().equalsIgnoreCase("estagiario"))) {
                    System.out.println(verificarPontofuncionario.getKey() + " não batem pontos!!");
                }
                //If Acaba aqui
                else if(exibirPonto.getKey().equals(id)){

                    registroObjeto.setPontoFuncionario(exibirPonto.getValue(), pontoFuncionario);

                    System.out.println("Ponto Registrado com Sucesso!!");

                    paginaInicial(bancoObjeto, registroObjeto);

                }
            }
            //FOR do listaFuncionarios acaba aqui
        }
        //For do Map ID termina aqui
    }


    public static void exibirPontoFuncionarios(BancoDeUsuarios bancoObjeto, RegistroPonto registroPonto) {

            for (Map.Entry<String, List<LocalTime>> pontoExibir : registroPonto.getPontoFuncionario().entrySet()) {
               System.out.println("|| Nome do Funcionário: " + pontoExibir.getKey() + "|| Ponto: " + pontoExibir.getValue());
            }
        }


    public static void exibirFuncionarios(BancoDeUsuarios bancoObjeto) {
        for (Map.Entry<Integer, String> idExibir : bancoObjeto.getIdFuncionario().entrySet()) {
            String nomeFuncionario = idExibir.getValue();

            //Estrutura FOR que verifica se os valores dentra collection ListaFuncionarios é igual a do idFuncionarios para exxibir o cargo
            for(Map.Entry<String, String> verficarCargo : bancoObjeto.getListaFuncionarios().entrySet()){
                if(verficarCargo.getValue().equalsIgnoreCase(nomeFuncionario)){

                    System.out.println(" ID: " + idExibir.getKey() + "|| Cargo: " + verficarCargo.getKey() + "|| Nome: " + nomeFuncionario);
                }
            }

        }
    }
}

