package com.mitrofanovbp.sat.service;

import com.mitrofanovbp.sat.domain.Satellite;
import com.mitrofanovbp.sat.domain.SatelliteConstellation;
import com.mitrofanovbp.sat.repository.ConstellationRepository;

import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Business service. NOTE:
 * Satellite creation is NOT here anymore (moved to factories).
 */
public final class SpaceOperationCenterService {

    private final ConstellationRepository repository;

    public SpaceOperationCenterService(ConstellationRepository repository) {
        this.repository = Objects.requireNonNull(repository, "repository");
    }

    public void createAndSaveConstellation(String name) {
        if (repository.containsConstellation(name)) {
            throw new IllegalArgumentException("Constellation already exists: " + name);
        }
        repository.addConstellation(new SatelliteConstellation(name));
    }

    public void addSatelliteToConstellation(String constellationName, Satellite satellite) {
        repository.getConstellation(constellationName).addSatellite(satellite);
    }

    public void executeConstellationMission(String constellationName) {
        repository.getConstellation(constellationName).executeAllMissions();
    }

    public void activateAllSatellites(String constellationName) {
        repository.getConstellation(constellationName).activateAll();
    }

    public String showConstellationStatus(String constellationName) {
        var c = repository.getConstellation(constellationName);

        var satellitesInfo = c.getSatellites().stream()
                .map(s -> "%s[%s] active=%s energy=%.1f status=%s"
                        .formatted(
                                s.getName(),
                                s.getType(),
                                s.getState().isActive(),
                                s.getEnergy().getBatteryLevel(),
                                s.getState().getStatusMessage()
                        ))
                .collect(Collectors.joining("\n"));

        return "Constellation: " + c.getName() + "\n" + satellitesInfo;
    }
}
