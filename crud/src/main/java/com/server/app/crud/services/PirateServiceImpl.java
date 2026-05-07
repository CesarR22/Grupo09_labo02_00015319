package com.server.app.crud.services;

import com.server.app.crud.dto.PirateDto;
import com.server.app.crud.entities.Pirate;
import com.server.app.crud.repositories.PirateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PirateServiceImpl implements PirateService {

    private final PirateRepository pirateRepository;

    @Override
    public Pirate createPirate(PirateDto pirateDto) {
        Pirate pirate = new Pirate();

        pirate.setName(pirateDto.getName());
        pirate.setBounty(pirateDto.getBounty());
        pirate.setCrew(pirateDto.getCrew());
        pirate.setIsAlive(pirateDto.getIsAlive());

        return pirateRepository.save(pirate);
    }

    @Override
    public List<Pirate> getAllPirates() {
        return pirateRepository.findAll();
    }

    @Override
    public Pirate getPirateById(UUID id) {
        return pirateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pirate not found"));
    }

    @Override
    public Pirate updatePirate(UUID id, PirateDto pirateDto) {
        Pirate existPirate = pirateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pirate not found"));

        existPirate.setName(pirateDto.getName());
        existPirate.setBounty(pirateDto.getBounty());
        existPirate.setCrew(pirateDto.getCrew());
        existPirate.setIsAlive(pirateDto.getIsAlive());

        return pirateRepository.save(existPirate);
    }

    @Override
    public Pirate deletePirate(UUID id) {
        Pirate existPirate = pirateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pirata perdido ayuda gente se a caido xxddd"));

        pirateRepository.deleteById(id);

        return existPirate;
    }
}