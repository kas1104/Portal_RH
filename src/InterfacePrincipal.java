import bancoDeUsuarios.BancoDeUsuarios;
import bancoDeUsuarios.RegistroPonto;

import static InterfacesOpcoes.PaginaInterfaces.paginaInicial;

public class InterfacePrincipal {
    //Função principal
    public static void main(String[] args){
        //Objetos instanciados das classes entidades referentes
        BancoDeUsuarios bancoObjeto = new BancoDeUsuarios();
        RegistroPonto registroObjeto = new RegistroPonto();

      //Metodo da Classe entidade que executará os processos dos sistema
      paginaInicial(bancoObjeto, registroObjeto);

    }
}
