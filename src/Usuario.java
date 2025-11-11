import java.util.ArrayList;
import java.util.Map;

public class Usuario implements ICliente, IAnunciante{

    private String id;
    private String nome;
    private String cpf;
    private String email;
    private Map<String, Object> localizacao;
    private String telefone;
    private String senha;
    private float notaGlobal;
    private boolean contaValidada;
    private ClienteRole clienteRole;
    private AnuncianteRole anuncianteRole;

    @Override
    public void criaAnuncio() {

    }

    @Override
    public void avaliaSolicitacaoChat(Negociacao negociacao) {

    }

    @Override
    public void validarExtensaoPrazo(FormularioDeAluguel formulario) {

    }

    @Override
    public void finalizarAluguel(FormularioDeAluguel formulario) {

    }

    @Override
    public ArrayList<Anuncio> buscarItem(String termo, String localizacao) {
        ArrayList<Anuncio> listaAnuncios = new ArrayList<Anuncio>();
        return listaAnuncios;
    }

    @Override
    public void solicitaChat(Anuncio item) {

    }
}
