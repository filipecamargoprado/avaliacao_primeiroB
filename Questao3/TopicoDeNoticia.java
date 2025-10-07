import java.util.ArrayList;
import java.util.List;

/**
 * Subject Concreto: Mantém o estado (última notícia) e uma lista de observers.
 * Quando o estado muda (uma nova notícia é publicada), ele notifica todos
 * os leitores registrados.
 */
public class TopicoDeNoticia implements Topico {
    private List<Leitor> leitores = new ArrayList<>();
    private String nome;
    private String ultimaNoticia;

    public TopicoDeNoticia(String nome) {
        this.nome = nome;
    }

    @Override
    public void registrar(Leitor leitor) {
        leitores.add(leitor);
    }

    @Override
    public void remover(Leitor leitor) {
        leitores.remove(leitor);
    }

    @Override
    public void notificarLeitores() {
        for (Leitor leitor : leitores) {
            leitor.atualizar(this.nome, this.ultimaNoticia);
        }
    }

    // Método que, ao ser chamado, muda o estado do tópico e dispara a notificação.
    public void publicarNovaNoticia(String tituloNoticia) {
        this.ultimaNoticia = tituloNoticia;
        System.out.printf("\n--- [Publicação] Nova notícia em '%s' ---\n", this.nome);
        notificarLeitores();
    }
}