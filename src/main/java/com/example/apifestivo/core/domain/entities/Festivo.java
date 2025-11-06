package com.example.apifestivo.core.domain.entities;

import java.time.LocalDate;

public class Festivo {
    private Integer id;
    private Pais pais;
    private TipoFestivo tipoFestivo;
    private String nombre;
    private Integer dia;
    private Integer mes;
    private Integer diasPascua;

    public Festivo() {
    }

    public Festivo(Integer id, Pais pais, TipoFestivo tipoFestivo, String nombre, Integer dia, Integer mes,
            Integer diasPascua) {
        this.id = id;
        this.pais = pais;
        this.tipoFestivo = tipoFestivo;
        this.nombre = nombre;
        this.dia = dia;
        this.mes = mes;
        this.diasPascua = diasPascua;
    }

    public boolean esFestivo(LocalDate fecha, int anio) {
        if (fecha == null) {
            return false;
        }

        if (tipoFestivo.getId() == 1) {
            return fecha.getDayOfMonth() == dia && fecha.getMonthValue() == mes;
        }

        if (tipoFestivo.getId() == 2) {
            LocalDate fechaFestivo = LocalDate.of(anio, mes, dia);
            if (fechaFestivo.getDayOfWeek().getValue() != 1) {
                fechaFestivo = fechaFestivo.plusDays(8 - fechaFestivo.getDayOfWeek().getValue());
            }
            return fecha.equals(fechaFestivo);
        }

        if (tipoFestivo.getId() == 3) {
            if (diasPascua == null)
                return false;
            LocalDate pascua = calcularPascua(anio);
            LocalDate fechaFestivo = pascua.plusDays(diasPascua);
            return fecha.equals(fechaFestivo);
        }

        if (tipoFestivo.getId() == 4) {
            if (diasPascua == null)
                return false;
            LocalDate pascua = calcularPascua(anio);
            LocalDate fechaFestivo = pascua.plusDays(diasPascua);
            if (fechaFestivo.getDayOfWeek().getValue() != 1) {
                fechaFestivo = fechaFestivo.plusDays(8 - fechaFestivo.getDayOfWeek().getValue());
            }
            return fecha.equals(fechaFestivo);
        }

        return false;
    }

    private LocalDate calcularPascua(int anio) {
        int a = anio % 19;
        int b = anio / 100;
        int c = anio % 100;
        int d = b / 4;
        int e = b % 4;
        int f = (b + 8) / 25;
        int g = (b - f + 1) / 3;
        int h = (19 * a + b - d - g + 15) % 30;
        int i = c / 4;
        int k = c % 4;
        int l = (32 + 2 * e + 2 * i - h - k) % 7;
        int m = (a + 11 * h + 22 * l) / 451;
        int mesPascua = (h + l - 7 * m + 114) / 31;
        int diaPascua = ((h + l - 7 * m + 114) % 31) + 1;

        return LocalDate.of(anio, mesPascua, diaPascua);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    public TipoFestivo getTipoFestivo() {
        return tipoFestivo;
    }

    public void setTipoFestivo(TipoFestivo tipoFestivo) {
        this.tipoFestivo = tipoFestivo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del festivo no puede ser nulo o vacío");
        }
        this.nombre = nombre;
    }

    public Integer getDia() {
        return dia;
    }

    public void setDia(Integer dia) {
        if (dia != null && (dia < 1 || dia > 31)) {
            throw new IllegalArgumentException("El día debe estar entre 1 y 31");
        }
        this.dia = dia;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        if (mes != null && (mes < 1 || mes > 12)) {
            throw new IllegalArgumentException("El mes debe estar entre 1 y 12");
        }
        this.mes = mes;
    }

    public Integer getDiasPascua() {
        return diasPascua;
    }

    public void setDiasPascua(Integer diasPascua) {
        this.diasPascua = diasPascua;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Festivo festivo = (Festivo) o;
        return id != null && id.equals(festivo.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Festivo{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", dia=" + dia +
                ", mes=" + mes +
                '}';
    }
}