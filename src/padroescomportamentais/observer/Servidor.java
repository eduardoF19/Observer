package padroescomportamentais.observer;

import java.util.ArrayList;
import java.util.List;

public class Servidor {

    private List<Observador> observadores = new ArrayList<>();
    private String nome;
    private String tipoJogo;
    private String modo;

    public Servidor(String nome, String tipoJogo, String modo) {
        this.nome = nome;
        this.tipoJogo = tipoJogo;
        this.modo = modo;
    }

    public void adicionarObservador(Observador observador) {
        observadores.add(observador);
    }

    public void enviarAtualizacao() {
        for (Observador o : observadores) {
            o.atualizar("atualização no " + this.toString());
        }
    }

    @Override
    public String toString() {
        return "Servidor{" +
                "nome='" + nome + '\'' +
                ", tipoJogo='" + tipoJogo + '\'' +
                ", modo='" + modo + '\'' +
                '}';
    }
}