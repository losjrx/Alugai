public enum TipoUsuario {
    CLIENTE(0),
    ANUNCIANTE(1);

    private final int codigo;

    TipoUsuario(int codigo) {
        this.codigo = codigo;
    }
}