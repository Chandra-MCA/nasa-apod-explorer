package com.example.apod.controller;

import com.example.apod.model.ApodResponse;
import com.example.apod.service.NasaApodService;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/apod")
public class ApodController {

    private final NasaApodService apodService;

    public ApodController(NasaApodService apodService) {
        this.apodService = apodService;
    }

    @GetMapping(value = "/today", produces = MediaType.APPLICATION_JSON_VALUE)
    public ApodResponse today() {
        return apodService.getToday();
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ApodResponse byDate(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        if (date == null) {
            return apodService.getToday();
        }
        return apodService.getByDate(date);
    }

    @GetMapping(value = "/recent", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ApodResponse> recent(@RequestParam(defaultValue = "10") int count) {
        int capped = Math.min(30, Math.max(1, count));
        return apodService.getRecent(capped);
    }

    @GetMapping(value = "/range", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ApodResponse> range(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
                                    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return apodService.getRange(start, end);
    }
}
