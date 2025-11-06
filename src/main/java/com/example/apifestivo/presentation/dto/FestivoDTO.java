package com.example.apifestivo.presentation.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

public class FestivoDTO {

    private String festivo;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private String fecha;

    public FestivoDTO() {
    }

    public FestivoDTO(String festivo, String fecha) {
        this.festivo = festivo;
        this.fecha = fecha;
    }

    public String getFestivo() {
        return festivo;
    }

    public void setFestivo(String festivo) {
        this.festivo = festivo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
