package uni1a;

public class VideoEducativo extends ContenidoAudiovisual {
    private String tema;
    private String instructor;

    public VideoEducativo(String titulo, int duracionEnMinutos, String genero, String tema, String instructor) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
        this.instructor = instructor;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("VIDEO EDUCATIVO:");
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos());
        System.out.println("Tema: " + tema);
        System.out.println("Instructor: " + instructor);
    }
}
