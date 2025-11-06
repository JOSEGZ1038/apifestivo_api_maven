package com.example.apifestivo.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VerificarFestivoResponse {

    @JsonProperty("es_festivo")
    private boolean esFestivo;

    public VerificarFestivoResponse() {
    }

    public VerificarFestivoResponse(boolean esFestivo) {
        this.esFestivo = esFestivo;
    }

    public boolean isEsFestivo() {
        return esFestivo;
    }

    public void setEsFestivo(boolean esFestivo) {
        this.esFestivo = esFestivo;
    }
}
