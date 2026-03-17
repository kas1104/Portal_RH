package bancoDeUsuarios;

import java.util.HashMap;
import java.util.Map;

public class BancoDeUsuarios {
    private Map<String, String> ListaFuncionarios = new HashMap<>();
    private String cargo;
    private String nomeFuncionario;

    public BancoDeUsuarios(String cargo, String nomeFuncionario){
        this.cargo = cargo;
        this.nomeFuncionario = nomeFuncionario;

        this.ListaFuncionarios.put(cargo, nomeFuncionario);
    }

    public BancoDeUsuarios(){

    }

    public Map<String, String> getListaFuncionarios() {
        return ListaFuncionarios;
    }

    public void setListaFuncionarios(Map<String, String> listaFuncionarios) {
        ListaFuncionarios = listaFuncionarios;
    }
}
