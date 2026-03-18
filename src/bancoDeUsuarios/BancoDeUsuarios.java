package bancoDeUsuarios;

//Bibliotecas
import java.util.HashMap;
import java.util.Map;

//Classe entidade que guarda os funcionarios cadastrados pelo usuario
public class BancoDeUsuarios {
    //Atributos que organizam o ID, cargo e nome do funcionario
    private Map<String, String> ListaFuncionarios = new HashMap<>();
    private Map<Integer, String> idFuncionario = new HashMap<>();

    //Construtor que instancia a classe
    public BancoDeUsuarios(){
    }

    //Função que retorna os valores dentro da Collection idFuncionarios
    public Map<Integer, String> getIdFuncionario() {
        return idFuncionario;
    }

    //Função que receber e atribui os dados definidos pelo usuario
    public void setIdFuncionario(Integer id ,String nomeFuncionario) {
        idFuncionario.put(id, nomeFuncionario);
    }

    //Função que retorna os valores dentro da Collection ListaFuncionarios
    public Map<String, String> getListaFuncionarios() {
        return ListaFuncionarios;
    }

    //Função que recebe e atribui os valores definidos pelo usuario
    public void setListaFuncionarios(String cargo, String nomeFuncionario) {
        ListaFuncionarios.put(cargo, nomeFuncionario);
    }
}
