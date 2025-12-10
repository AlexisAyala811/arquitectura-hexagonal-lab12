package com.tuempresa.hexagonal.dominio.modelo;

public class Tarea {
    private Long id;
    private String titulo;
    private boolean completada;

    public Tarea(Long id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.completada = false;
    }

    public void completar() {
        this.completada = true;
    }

    // Getters
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public boolean isCompletada() { return completada; }
}
