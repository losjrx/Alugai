import java.util.Date;

public class Negociacao implements IGerenciadorStatus {

    private String id;
    private boolean status;
    private FormularioDeAluguel formularioDeAluguel;

    public FormularioDeAluguel evocarFormularioDeAluguel(){
        formularioDeAluguel = new FormularioDeAluguel();
        return formularioDeAluguel;
    }

    @Override
    public boolean getStatus() {
        return this.status;
    }

    @Override
    public void atualizarStatus(boolean novoStatus) {

    }
}
