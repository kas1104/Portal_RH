package bancoDeUsuarios;


import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

public class RegistroPonto {
    private Map<String, LocalTime> pontoFuncionario = new HashMap<>();

    public RegistroPonto(){

    }

    public Map<String, LocalTime> getPontoFuncionario() {
        return pontoFuncionario;
    }

    public void setPontoFuncionario(String nomeFuncionario, LocalTime registroPonto) {
        pontoFuncionario.put(nomeFuncionario, registroPonto);
    }
}
