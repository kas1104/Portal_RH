import bancoDeUsuarios.BancoDeUsuarios;

import static InterfacesOpcoes.PaginaInterfaces.paginaInicial;

public class InterfacePrincipal {
    public static void main(String[] args){
        BancoDeUsuarios bancoObjeto = new BancoDeUsuarios();

      paginaInicial(bancoObjeto);

    }
}
