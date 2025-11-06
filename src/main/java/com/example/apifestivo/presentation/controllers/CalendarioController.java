package com.example.apifestivo.presentation.controllers;

import com.example.apifestivo.core.application.services.FestivoService;
import com.example.apifestivo.core.domain.entities.Festivo;
import com.example.apifestivo.presentation.dto.FestivoDTO;
import com.example.apifestivo.presentation.dto.VerificarFestivoResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/calendario")
@CrossOrigin(origins = "*")
public class CalendarioController {

    private final FestivoService festivoService;

    public CalendarioController(FestivoService festivoService) {
        this.festivoService = festivoService;
    }

    @GetMapping("/verificar/{paisId}/{anio}/{mes}/{dia}")
    public ResponseEntity<?> verificarFestivo(
            @PathVariable Integer paisId,
            @PathVariable int anio,
            @PathVariable int mes,
            @PathVariable int dia) {

        try {
            if (mes < 1 || mes > 12) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "El mes debe estar entre 1 y 12"));
            }

            if (dia < 1 || dia > 31) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "El día debe estar entre 1 y 31"));
            }

            LocalDate fecha;
            try {
                fecha = LocalDate.of(anio, mes, dia);
            } catch (Exception e) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Fecha no válida"));
            }

            boolean esFestivo = festivoService.esFestivo(fecha, paisId);

            return ResponseEntity.ok(new VerificarFestivoResponse(esFestivo));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error interno del servidor"));
        }
    }

    @GetMapping("/festivos/{paisId}/{anio}")
    public ResponseEntity<?> obtenerFestivosPorAnio(
            @PathVariable Integer paisId,
            @PathVariable int anio) {

        try {
            List<Festivo> festivos = festivoService.obtenerFestivosPorPaisYAnio(paisId, anio);

            List<FestivoDTO> festivosDTO = festivos.stream()
                    .map(festivo -> {
                        LocalDate fechaCalculada = calcularFechaFestivo(festivo, anio);
                        return new FestivoDTO(
                                festivo.getNombre(),
                                fechaCalculada.toString());
                    })
                    .sorted((f1, f2) -> f1.getFecha().compareTo(f2.getFecha()))
                    .collect(Collectors.toList());

            return ResponseEntity.ok(festivosDTO);

        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error interno del servidor: " + e.getMessage()));
        }
    }

    private LocalDate calcularFechaFestivo(Festivo festivo, int anio) {
        if (festivo.getTipoFestivo().getId() == 1) {
            return LocalDate.of(anio, festivo.getMes(), festivo.getDia());
        }

        if (festivo.getTipoFestivo().getId() == 2) {
            LocalDate fecha = LocalDate.of(anio, festivo.getMes(), festivo.getDia());
            if (fecha.getDayOfWeek().getValue() != 1) {
                fecha = fecha.plusDays(8 - fecha.getDayOfWeek().getValue());
            }
            return fecha;
        }

        if (festivo.getTipoFestivo().getId() == 3) {
            LocalDate pascua = calcularPascua(anio);
            return pascua.plusDays(festivo.getDiasPascua());
        }

        if (festivo.getTipoFestivo().getId() == 4) {
            LocalDate pascua = calcularPascua(anio);
            LocalDate fecha = pascua.plusDays(festivo.getDiasPascua());
            if (fecha.getDayOfWeek().getValue() != 1) {
                fecha = fecha.plusDays(8 - fecha.getDayOfWeek().getValue());
            }
            return fecha;
        }

        return LocalDate.of(anio, festivo.getMes(), festivo.getDia());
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
}
