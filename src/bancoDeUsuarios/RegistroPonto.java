package bancoDeUsuarios;

//Bibliotecas
import java.time.LocalDateTime;
import java.util.*;

//Classe entidade que possui os valores para registrar o ponto
public class RegistroPonto {
    //Atributo que recebe o ponto dos funcionarios
    private Map<String, List<LocalDateTime>> pontoFuncionario = new HashMap<>();

    //Construtor que instancia a classe RegistroPonto
    public RegistroPonto(){
    }

    //Função que retorna os valores dentro do map
    public Map<String, List<LocalDateTime>> getPontoFuncionario() {
        return pontoFuncionario;
    }

    //Função que recebe e atribui os valores digitados pelo usuario e os atribui a collection
    public void setPontoFuncionario(String nomeFuncionario, LocalDateTime registrarPonto) {

        //Parametro que adiciona os valores a collection, em especial a List que é possivel estar associada a Map permitindo melhor organização
        pontoFuncionario.computeIfAbsent(nomeFuncionario, F -> new ArrayList<>()).add(registrarPonto);
    }
}
