package uni1a;

public class Main {

    public static void main(String[] args) {

        // PELÍCULA: Grown Ups 2
        Pelicula pelicula = new Pelicula("Grown Ups 2", 101, "Comedia", "Sony Pictures");
        Actor actor1 = new Actor("Adam Sandler", 57);
        Actor actor2 = new Actor("Kevin James", 58);
        Actor actor3 = new Actor("Chris Rock", 58);
        pelicula.agregarActor(actor1);
        pelicula.agregarActor(actor2);
        pelicula.agregarActor(actor3);
        pelicula.mostrarDetalles();

        // SERIE: Snowfall
        SerieDeTV serie = new SerieDeTV("Snowfall", 55, "Drama");
        Temporada t1 = new Temporada(1, 10);
        Temporada t2 = new Temporada(2, 10);
        Temporada t3 = new Temporada(3, 10);
        Temporada t4 = new Temporada(4, 10);
        Temporada t5 = new Temporada(5, 10);
        Temporada t6 = new Temporada(6, 10);
        serie.agregarTemporada(t1);
        serie.agregarTemporada(t2);
        serie.agregarTemporada(t3);
        serie.agregarTemporada(t4);
        serie.agregarTemporada(t5);
        serie.agregarTemporada(t6);
        serie.mostrarDetalles();

        // DOCUMENTAL (igual que antes)
        Documental doc = new Documental("Cosmos", 45, "Science", "Astronomy");
        Investigador inv1 = new Investigador("Carl Sagan", "Astrofísica");
        Investigador inv2 = new Investigador("Neil deGrasse Tyson", "Astrofísica");
        doc.agregarInvestigador(inv1);
        doc.agregarInvestigador(inv2);
        doc.mostrarDetalles();
    }
}
