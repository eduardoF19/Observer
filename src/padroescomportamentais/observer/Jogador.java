package padroescomportamentais.observer;

public class Jogador implements Observador {

    private String nome;
    private String ultimaNotificacao;

    public Jogador(String nome) {
        this.nome = nome;
    }

    public void conectar(Servidor servidor) {
        servidor.adicionarObservador(this);
    }

    public String getUltimaNotificacao() {
        return ultimaNotificacao;
    }

    @Override
    public void atualizar(String mensagem) {
        this.ultimaNotificacao = nome + ", " + mensagem;
    }
}