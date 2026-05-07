package com.server.app.crud.services;

import com.server.app.crud.dto.PirateDto;
import com.server.app.crud.entities.Pirate;

import java.util.List;
import java.util.UUID;

public interface PirateService {

    Pirate createPirate(PirateDto pirateDto);

    List<Pirate> getAllPirates();

    Pirate getPirateById(UUID id);

    Pirate updatePirate(UUID id, PirateDto pirateDto);

    Pirate deletePirate(UUID id);
}
