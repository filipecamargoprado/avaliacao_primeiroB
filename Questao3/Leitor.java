/**
 * Interface Observer: Define o método de atualização que será chamado
 * pelo Subject (Topico) quando uma nova notícia for publicada.
 */
public interface Leitor {
    void atualizar(String nomeTopico, String tituloNoticia);
}