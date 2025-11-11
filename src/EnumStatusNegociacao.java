public enum EnumStatusNegociacao {
    EM_NEGOCIACAO(0),
    LOCACAO_NEGOCIADA(1);

    private final int codigo;

    EnumStatusNegociacao(int codigo) {
        this.codigo = codigo;
    }
}