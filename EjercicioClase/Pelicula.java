package Clases.EjercicioClase;

public class Pelicula implements Comparable<Pelicula>{
    private String nombre;
    private String director;
    private String genero;
    private double duracion;
    private int anio;
    private double rating;

    public Pelicula(String nombre, String director, String genero, double duracion, int anio, double rating) {
        this.anio = anio;
        this.director = director;
        this.duracion = duracion;
        this.genero = genero;
        this.nombre = nombre;
        this.rating = rating;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public double getDuracion() {
        return duracion;
    }

    public void setDuracion(double duracion) {
        this.duracion = duracion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Película{" +
                "anio=" + anio +
                ", nombre='" + nombre + '\'' +
                ", director='" + director + '\'' +
                ", genero='" + genero + '\'' +
                ", duracion=" + duracion +
                ", rating=" + rating +
                '}';
    }

    @Override
    public int compareTo(Pelicula otra) {
        return this.getNombre().compareTo(otra.getNombre());
    }
}
