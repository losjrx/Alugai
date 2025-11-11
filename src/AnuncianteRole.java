import java.util.List;

public class AnuncianteRole implements IAnunciante{

    private List<Anuncio> itensAnunciados;

    private List<Avaliacao> listaDeAvaliacoesAnunciante;

    private float notaAnunciante;

    @Override
    public void criaAnuncio() {

    }

    @Override
    public void avaliaSolicitacaoChat(Negociacao negociacao) {

    }

    @Override
    public void validarExtensaoPrazo(FormularioDeAluguel formularioDeAluguel) {

    }

    @Override
    public void finalizarAluguel(FormularioDeAluguel formularioDeAluguel) {

    }
}
