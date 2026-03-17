package bancoDeUsuarios;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BancoDeUsuarios {
    private Map<String, String> ListaFuncionarios = new HashMap<>();
    private Map<Integer, String> idFuncionario = new HashMap<>();

    public BancoDeUsuarios(){

    }

    //Id funcionario
    public Map<Integer, String> getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(Integer id ,String nomeFuncionario) {
        idFuncionario.put(id, nomeFuncionario);
    }

    //Lista Funcionarios
    public Map<String, String> getListaFuncionarios() {
        return ListaFuncionarios;
    }

    public void setListaFuncionarios(String cargo, String nomeFuncionario) {
        ListaFuncionarios.put(cargo, nomeFuncionario);
    }
}
