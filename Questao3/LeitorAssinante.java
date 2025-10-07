/**
 * Observer Concreto: Mantém uma referência ao seu "dono" (o nome do leitor)
 * e implementa o método de atualização para reagir à notificação.
 */
public class LeitorAssinante implements Leitor {
    private String nome;

    public LeitorAssinante(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String nomeTopico, String tituloNoticia) {
        System.out.printf("Notificação para %s: Nova notícia no tópico '%s': \"%s\"\n",
                this.nome, nomeTopico, tituloNoticia);
    }
}