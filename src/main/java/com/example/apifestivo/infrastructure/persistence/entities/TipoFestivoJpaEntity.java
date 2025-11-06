package com.example.apifestivo.infrastructure.persistence.entities;

import jakarta.persistence.*;


@Entity
@Table(name = "tipo_festivo")
public class TipoFestivoJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String tipo;

    public TipoFestivoJpaEntity() {
    }

    public TipoFestivoJpaEntity(Integer id, String tipo) {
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
        this.tipo = tipo;
    }
}