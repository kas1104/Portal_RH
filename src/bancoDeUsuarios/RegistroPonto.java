package bancoDeUsuarios;


import java.time.LocalTime;
import java.util.*;

public class RegistroPonto {
    private Map<String, List<LocalTime>> pontoFuncionario = new HashMap<>();

    public RegistroPonto(){

    }

    //Registro de ponto do Funcionario
    public Map<String, List<LocalTime>> getPontoFuncionario() {
        return pontoFuncionario;
    }

    public void setPontoFuncionario(String nomeFuncionario, LocalTime registrarPonto) {
        pontoFuncionario.computeIfAbsent(nomeFuncionario, F -> new ArrayList<>()).add(registrarPonto);
    }
}
