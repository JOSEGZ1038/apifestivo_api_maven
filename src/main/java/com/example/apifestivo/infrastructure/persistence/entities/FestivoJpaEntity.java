package com.example.apifestivo.infrastructure.persistence.entities;

import jakarta.persistence.*;


@Entity
@Table(name = "festivo")
public class FestivoJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "pais_id", nullable = false)
    private PaisJpaEntity pais;

    @ManyToOne
    @JoinColumn(name = "tipo_id", nullable = false)
    private TipoFestivoJpaEntity tipoFestivo;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private Integer dia;

    @Column(nullable = false)
    private Integer mes;

    @Column
    private Integer diasPascua;

    public FestivoJpaEntity() {
    }

    public FestivoJpaEntity(Integer id, PaisJpaEntity pais, TipoFestivoJpaEntity tipoFestivo,
            String nombre, Integer dia, Integer mes, Integer diasPascua) {
        this.id = id;
        this.pais = pais;
        this.tipoFestivo = tipoFestivo;
        this.nombre = nombre;
        this.dia = dia;
        this.mes = mes;
        this.diasPascua = diasPascua;
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public PaisJpaEntity getPais() {
        return pais;
    }

    public void setPais(PaisJpaEntity pais) {
        this.pais = pais;
    }

    public TipoFestivoJpaEntity getTipoFestivo() {
        return tipoFestivo;
    }

    public void setTipoFestivo(TipoFestivoJpaEntity tipoFestivo) {
        this.tipoFestivo = tipoFestivo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getDia() {
        return dia;
    }

    public void setDia(Integer dia) {
        this.dia = dia;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public Integer getDiasPascua() {
        return diasPascua;
    }

    public void setDiasPascua(Integer diasPascua) {
        this.diasPascua = diasPascua;
    }
}