import java.util.List;

public interface ICliente {

    public List<Anuncio> buscarItem(String termo, String localizacao);

    public void solicitaChat(Anuncio item);

}
