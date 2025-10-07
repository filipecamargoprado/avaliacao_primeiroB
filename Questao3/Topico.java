/**
 * Interface Subject: Define os métodos para registrar, remover e notificar
 * os observers (Leitores).
 */
public interface Topico {
    void registrar(Leitor leitor);
    void remover(Leitor leitor);
    void notificarLeitores();
}