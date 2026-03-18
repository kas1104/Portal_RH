package InterfacesOpcoes;
//Conexão com as classes entidade
import bancoDeUsuarios.BancoDeUsuarios;
import bancoDeUsuarios.RegistroPonto;

//Bibliotecas
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

//Classe que possui todas as funções que executam os processos do sistema
public class PaginaInterfaces {

    //Função que exibe o menu do sistema que pergunta ao usuário o que ele deseja realizar
    public static void paginaInicial(BancoDeUsuarios bancoObjeto, RegistroPonto registroObjeto) {
        //Objeto instanciado da classe Scanner
        Scanner sc = new Scanner(System.in);
        //Variavel booleana que serve para evitar erros de digitação
        boolean verifica = true;

        //Titulo do Menu
        System.out.println("###################################Bem-Vindo a empresa Human Resources###################################");

        //Estrutura de repetição que retorna e exibirá as opções novamente ao usuario caso haja um erro de digitação
        do {
            //Estrutura de tratamento de exceções que previne que o sistema feche e retorna ao menu principal
            try {
                //Mensagem que pergunta ao usuario qual operação quer realizar
                System.out.println("\nDeseja realizar qual das seguintes opções abaixo:" +
                        "\n1-Criar um novo usuario na empresa" +
                        "\n2-Registrar Horarios dos pontos dos empregados" +
                        "\n3-Exibir Funcionarios!" +
                        "\n4-Ver os pontos!" +
                        "\n5-Sair");
                //Variavel que ira passar para o processo que o usuario jeseja realizar
                int decidir = sc.nextInt();

                //Estrutura Condicional que retorna o metodo que o usuario escolheu para utilizar
                switch (decidir) {
                    //Caso 1: que possui o metodo de cadastrar um usuario no sistema e possui os parametro de scanner, e das classes entidades
                    case 1:
                        cadastrarUsuario(sc, bancoObjeto, registroObjeto);
                        break;
                    case 2:
                    //Caso 2: que possui o metodo de registrar um ponto de um usuario ja existente
                        registrarPonto(sc, registroObjeto, bancoObjeto);
                        break;
                    case 3:
                    //Caso 3 que possui o metodo de exibir os funcionarios registrados no sistema
                        exibirFuncionarios(bancoObjeto);
                        break;
                    case 4:
                    //Caso 4 que possui o metodo de exibir os pontos de cada um dos funcionarios
                        exibirPontoFuncionarios(bancoObjeto, registroObjeto);
                        break;
                    case 5:
                        //Parametro que encerra o sistema
                        System.exit(0);
                        //Caso o valor não seja compativel com nenhum dos casos ele retorná para o menu principal
                    default:
                        System.out.println("Digite um valor valido!!");
                        break;
                }

                //Parametro catch do tratamento de exceções que retornará a mensagem abaixo, junto com o erro que o sistema apresentar ao usuario
            } catch (Exception excecaoValida) {
                System.out.println("Digite um valor valido!!" + excecaoValida.getMessage());

                //Parametro que limpa o buffer da memoria
                sc.nextLine();
            }
            //Parametor while da estrutura de repetição que é sempre verdadeira para evitar erros de finalização do sistema sem conhecimento
        } while (verifica);

        //Parametro que fecha o Scanner para evitar vazamento de memoria
        sc.close();
    }

    //Função de cadastrar um usuario no Sistema
    public static void cadastrarUsuario(Scanner sc, BancoDeUsuarios bancoObjeto, RegistroPonto registroObjeto) {

        //Estrutura for que adiciona sempre um novo usuario
        for (int x = 0; x < bancoObjeto.getListaFuncionarios().size() + 1; x++) {


            //Collection List que possui os cargos dos funcionarios disponiveis para cadastro
            List<String> cargoF = Arrays.asList("gerente", "coordenador", "analista", "assistente", "estagiario");

            //Parametro que limpa o buffer da memoria
            sc.nextLine();

            //Mensagem que pergunta ao usuario qual cargo do funcionario que será colocado
            System.out.println("Digite o cargo do Funcionário: Gerente, Coordenador, Analista, Assistente ou Estagiario");
            String cargo = sc.nextLine();

            //Estrutura Condicional que verifica se o cargo que o usuario está digitando é valido
            if (cargoF.stream().anyMatch(cargo.toLowerCase()::contains)) {

                //Se ele possuir algum destes cargos, ele perguntará os restos das informações para o usuario

                //Mensagem que pergunta o nome do funcionario
                System.out.println("\nDigite o nome do Funcionário: ");
                String nomeFuncionario = sc.nextLine();

                //Mensagem que pergunta o ID do funcionario
                System.out.println("\nDigite a ID do funcionario: ");
                Integer id = sc.nextInt();

                //Parametro do Objeto instanciado que recebe as variaveis digitadas pelo usuario para compor a ID
                bancoObjeto.setIdFuncionario(id, nomeFuncionario);

                //Parametro do Objeto instanciado que recebe as variaveis digitadas pelo usuario para compor o cadastro do nome e cargo do funcionario
                bancoObjeto.setListaFuncionarios(cargo.toUpperCase(), nomeFuncionario);

                //Mensagem informando que o cadastro foi realizado com sucesso
                System.out.println("Cadastro realizado com sucesso!!!");

                //Metodo que retorna ao menu principal
                paginaInicial(bancoObjeto, registroObjeto);
            }
            //If Acaba aqui
            else {
                System.out.println("Digite um valor valido!!!");
            }

            //FOR termina aqui
        }
    }

    //Função que registra o ponto do funcionario
    public static void registrarPonto(Scanner sc, RegistroPonto registroObjeto, BancoDeUsuarios bancoObjeto) {
        //Variaveis que determinam os horarios, o ponto e os limites de horario que o funcionario pode realizar o ponto
        LocalDateTime pontoFuncionario = LocalDateTime.now().withNano(0).withSecond(0).minusHours(1);
        LocalTime definirHorario = LocalTime.now();
        LocalTime horarioDeTrabalho = LocalTime.of(18, 0);
        LocalTime horarioDe3 = horarioDeTrabalho.plusHours(3);
        LocalTime horarioDe5 = horarioDeTrabalho.plusHours(5);
        LocalTime limiteComeco = LocalTime.of(6, 0);
        LocalTime limiteFim = LocalTime.of(22, 0);

        //Mensagem que pergunta o ID do funcionario
        System.out.println("Digite a id do Funcionário:");
        int id = sc.nextInt();

        //Estrutura de repetição que recebe os dados da coleção IdFuncionario
        for (Map.Entry<Integer, String> exibirPonto : bancoObjeto.getIdFuncionario().entrySet()) {

            //Estrutura Condicional que verfica se o ID do funcionario é valido e se o horario e batida é permitido
            if(exibirPonto.getKey().equals(id) && (!definirHorario.isBefore(limiteComeco))
                    && definirHorario.isBefore(limiteFim)){

            //Estrutura de repetição que recebe a collecction listaFuncionarios
            for(Map.Entry<String, String> verificarPontofuncionario : bancoObjeto.getListaFuncionarios().entrySet()) {

                //Se o id existir ele retorna o parametro abaixo
                //Estrutura de Condição que verifica se o funcionario é Gerente ou Estagiario e retorna as especificações determinadas pelo Cliente
                if (verificarPontofuncionario.getValue().equalsIgnoreCase(exibirPonto.getValue()) &&
                        (verificarPontofuncionario.getKey().equalsIgnoreCase("gerente") || verificarPontofuncionario.getKey().equalsIgnoreCase("estagiario")))
                {
                    System.out.println(verificarPontofuncionario.getKey() + " não batem pontos!!");

                    paginaInicial(bancoObjeto, registroObjeto);
                }
                //IF DO GERENTE ACABA AQUI

                //Estrutura de Condição que verifica se o funcionario é Analista ou Assistente e retorna as especificações determinadas pelo Cliente
                else if (verificarPontofuncionario.getValue().equalsIgnoreCase(exibirPonto.getValue()) && definirHorario.isBefore(horarioDe3) &&
                        (verificarPontofuncionario.getKey().equalsIgnoreCase("analista") || verificarPontofuncionario.getKey().equalsIgnoreCase("assistente")))
                {
                    registroObjeto.setPontoFuncionario(exibirPonto.getValue(), pontoFuncionario);

                    System.out.println("Ponto Registrado com Sucesso!!");

                    paginaInicial(bancoObjeto, registroObjeto);
                }
                //If Acaba aqui

                //Estrutura de Condição que verifica se o funcionario é COORDENADOR e retorna as especificações determinadas pelo Cliente
                else if (verificarPontofuncionario.getValue().equalsIgnoreCase(exibirPonto.getValue()) && definirHorario.isBefore(horarioDe5) &&
                        (verificarPontofuncionario.getKey().equalsIgnoreCase("coordenador")))
                {
                    registroObjeto.setPontoFuncionario(exibirPonto.getValue(), pontoFuncionario);

                    System.out.println("Ponto Registrado com Sucesso!!");

                    paginaInicial(bancoObjeto, registroObjeto);
                }

                //FOR Listafuncionarios acaba aqui
            }

            }

            //IF que verifica o intervalo de tempo acaba aqui
        }
            //FOR do listaFuncionarios acaba aqui
    }


    //Função que exibe os pontos dos funcionarios
    public static void exibirPontoFuncionarios(BancoDeUsuarios bancoObjeto, RegistroPonto registroPonto) {
        //Estrutura de repetição que percorre todo o Map e exibe ao usuario
            for (Map.Entry<String, List<LocalDateTime>> pontoExibir : registroPonto.getPontoFuncionario().entrySet()) {
               System.out.println("|| Nome do Funcionário: " + pontoExibir.getKey() + "|| Ponto: " + pontoExibir.getValue());
            }
    }

    //Função que exibe a lista de funcionarios
    public static void exibirFuncionarios(BancoDeUsuarios bancoObjeto) {
        //Estrutura de repetição que retorna os valores da ID e do nome do funcionario
        for (Map.Entry<Integer, String> idExibir : bancoObjeto.getIdFuncionario().entrySet()) {
            String nomeFuncionario = idExibir.getValue();

            //Estrutura de repetição que possui uma estrutura de condição
            // que verifica se os valores dentro collection ListaFuncionarios é igual a da Collection idFuncionarios para exibir o cargo
            for(Map.Entry<String, String> verficarCargo : bancoObjeto.getListaFuncionarios().entrySet()){
                if(verficarCargo.getValue().equalsIgnoreCase(nomeFuncionario)){
                    System.out.println(" ID: " + idExibir.getKey() + "|| Cargo: " + verficarCargo.getKey() + "|| Nome: " + nomeFuncionario);
                }

            }

        }
    }
}


