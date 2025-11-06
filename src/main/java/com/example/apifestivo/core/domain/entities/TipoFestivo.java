package com.example.apifestivo.core.domain.entities;


public class TipoFestivo {
    private Integer id;
    private String tipo;

    public TipoFestivo() {
    }

    public TipoFestivo(Integer id, String tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de festivo no puede ser nulo o vacío");
        }
        this.tipo = tipo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        TipoFestivo that = (TipoFestivo) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "TipoFestivo{" +
                "id=" + id +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}