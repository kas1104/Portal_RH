package bancoDeUsuarios;


import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

public class RegistroPonto {
    private Map<String, List<LocalDateTime>> pontoFuncionario = new HashMap<>();

    public RegistroPonto(){

    }

    //Registro de ponto do Funcionario
    public Map<String, List<LocalDateTime>> getPontoFuncionario() {
        return pontoFuncionario;
    }

    public void setPontoFuncionario(String nomeFuncionario, LocalDateTime registrarPonto) {
        pontoFuncionario.computeIfAbsent(nomeFuncionario, F -> new ArrayList<>()).add(registrarPonto);
    }



}
