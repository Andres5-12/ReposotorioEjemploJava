package org.example;

public class Libro {

    // ATRIBUTOS
    private String titulo;
    private String fechaPublicacion;
    private Autor autor; // Asociación con Autor

    // CONSTRUCTORES

    public Libro() {
    }

    public Libro(String titulo, String fechaPublicacion, Autor autor) {
        this.titulo = titulo;
        this.fechaPublicacion = fechaPublicacion;
        this.autor = autor;
    }

    // GETTERS Y SETTERS

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "Titulo='" + titulo + '\'' +
                ", Fecha de Publicacion='" + fechaPublicacion + '\'' +
                ", Autor=" + autor.getNombre() +
                '}';
    }
}
