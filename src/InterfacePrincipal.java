import bancoDeUsuarios.BancoDeUsuarios;
import bancoDeUsuarios.RegistroPonto;

import static InterfacesOpcoes.PaginaInterfaces.paginaInicial;

public class InterfacePrincipal {
    public static void main(String[] args){
        BancoDeUsuarios bancoObjeto = new BancoDeUsuarios();
        RegistroPonto registroObjeto = new RegistroPonto();

      paginaInicial(bancoObjeto, registroObjeto);

    }
}
