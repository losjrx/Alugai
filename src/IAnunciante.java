public interface IAnunciante {

    public void criaAnuncio();

    public void avaliaSolicitacaoChat(Negociacao negociacao);

    public void validarExtensaoPrazo(FormularioDeAluguel formulario);

    public void finalizarAluguel(FormularioDeAluguel formulario);
}