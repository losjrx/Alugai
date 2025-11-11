import java.util.List;
import java.util.Map;

public class Anuncio {

    private String id;
    private String nome;
    private String descricao;
    private List<byte[]> fotos;
    private float valorDiaria;
    private List<Negociacao> negociacoes;
    private boolean disponibilidade;

    @Override
    public String toString() {
        return "Anuncio{" +
                "[...]";
    }
}
