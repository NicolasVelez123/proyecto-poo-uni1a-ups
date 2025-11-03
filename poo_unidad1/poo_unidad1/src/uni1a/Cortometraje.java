package uni1a;

public class Cortometraje extends ContenidoAudiovisual {
    private String director;
    private boolean premiado;

    public Cortometraje(String titulo, int duracionEnMinutos, String genero, String director, boolean premiado) {
        super(titulo, duracionEnMinutos, genero);
        this.director = director;
        this.premiado = premiado;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("CORTOMETRAJE:");
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Director: " + director);
        System.out.println("Premiado: " + premiado);
    }
}
