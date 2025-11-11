import java.util.ArrayList;

public class ClienteRole implements ICliente {

    private ArrayList<FormularioDeAluguel> alugueisAtivos;

    private ArrayList<Avaliacao> avaliacoesCliente;

    private float notaCliente;

    @Override
    public ArrayList<Anuncio> buscarItem(String termo, String localizacao) {
        ArrayList<Anuncio> listaAnuncios = new ArrayList<Anuncio>();
        return listaAnuncios;
    }

    @Override
    public void solicitaChat(Anuncio item) {

    }

}
