package com.server.app.crud.controller;

import com.server.app.crud.dto.PirateDto;
import com.server.app.crud.entities.Pirate;
import com.server.app.crud.services.PirateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pirates")
@RequiredArgsConstructor
public class PirateController {

    private final PirateService pirateService;

    @PostMapping("/create")
    public ResponseEntity<Pirate> createPirate(@RequestBody PirateDto pirateDto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pirateService.createPirate(pirateDto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Pirate>> getAllPirates() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(pirateService.getAllPirates());
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Pirate> getPirateById(@PathVariable UUID id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(pirateService.getPirateById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Pirate> updatePirate(
            @PathVariable UUID id,
            @RequestBody PirateDto pirateDto
    ) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(pirateService.updatePirate(id, pirateDto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Pirate> deletePirate(@PathVariable UUID id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(pirateService.deletePirate(id));
    }
}