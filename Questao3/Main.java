public class Main {
    public static void main(String[] args) {
        // Criando os tópicos (Subjects)
        TopicoDeNoticia topicoEsportes = new TopicoDeNoticia("Esportes");
        TopicoDeNoticia topicoTecnologia = new TopicoDeNoticia("Tecnologia");

        // Criando os leitores (Observers)
        Leitor leitorFilipe = new LeitorAssinante("Filipe");
        Leitor leitorAna = new LeitorAssinante("Ana");
        Leitor leitorCarlos = new LeitorAssinante("Carlos");

        // Inscrevendo os leitores nos tópicos de interesse
        // Filipe e Carlos se interessam por Tecnologia
        topicoTecnologia.registrar(leitorFilipe);
        topicoTecnologia.registrar(leitorCarlos);

        // Ana e Carlos se interessam por Esportes
        topicoEsportes.registrar(leitorAna);
        topicoEsportes.registrar(leitorCarlos);

        // Publicando notícias
        topicoTecnologia.publicarNovaNoticia("Google anuncia novo modelo de IA Gemini 2.0");
        topicoEsportes.publicarNovaNoticia("Brasil vence a final da Copa do Mundo");

        // Carlos decide não receber mais notícias de tecnologia
        System.out.println("\n--- Carlos cancela a inscrição de Tecnologia ---\n");
        topicoTecnologia.remover(leitorCarlos);

        // Publicando outra notícia de tecnologia
        topicoTecnologia.publicarNovaNoticia("Lançamento do novo iPhone 20");
    }
}