package padroescomportamentais.observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JogadorTest {

    @Test
    void deveNotificarUmJogador() {
        Servidor servidor = new Servidor("Brasil-1", "FPS", "Ranked");
        Jogador jogador = new Jogador("Jogador 1");
        jogador.conectar(servidor);
        servidor.enviarAtualizacao();
        assertEquals("Jogador 1, atualização no Servidor{nome='Brasil-1', tipoJogo='FPS', modo='Ranked'}", jogador.getUltimaNotificacao());
    }

    @Test
    void deveNotificarJogadores() {
        Servidor servidor = new Servidor("Brasil-1", "FPS", "Ranked");
        Jogador jogador1 = new Jogador("Jogador 1");
        Jogador jogador2 = new Jogador("Jogador 2");
        jogador1.conectar(servidor);
        jogador2.conectar(servidor);
        servidor.enviarAtualizacao();
        assertEquals("Jogador 1, atualização no Servidor{nome='Brasil-1', tipoJogo='FPS', modo='Ranked'}", jogador1.getUltimaNotificacao());
        assertEquals("Jogador 2, atualização no Servidor{nome='Brasil-1', tipoJogo='FPS', modo='Ranked'}", jogador2.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarJogador() {
        Servidor servidor = new Servidor("Brasil-1", "FPS", "Ranked");
        Jogador jogador = new Jogador("Jogador 1");
        servidor.enviarAtualizacao();
        assertEquals(null, jogador.getUltimaNotificacao());
    }

    @Test
    void deveNotificarJogadorServidorCorreto() {
        Servidor servidorA = new Servidor("Brasil-1", "FPS", "Ranked");
        Servidor servidorB = new Servidor("EUA-1", "FPS", "Casual");
        Jogador jogador1 = new Jogador("Jogador 1");
        Jogador jogador2 = new Jogador("Jogador 2");
        jogador1.conectar(servidorA);
        jogador2.conectar(servidorB);
        servidorA.enviarAtualizacao();
        assertEquals("Jogador 1, atualização no Servidor{nome='Brasil-1', tipoJogo='FPS', modo='Ranked'}", jogador1.getUltimaNotificacao());
        assertEquals(null, jogador2.getUltimaNotificacao());
    }
}