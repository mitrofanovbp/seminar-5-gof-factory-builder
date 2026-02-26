package com.mitrofanovbp.sat.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class SatelliteConstellation {

    private final String name;
    private final List<Satellite> satellites = new ArrayList<>();

    public SatelliteConstellation(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    public void addSatellite(Satellite satellite) {
        satellites.add(Objects.requireNonNull(satellite, "satellite"));
    }

    public void executeAllMissions() {
        for (Satellite s : satellites) {
            s.performMission();
        }
    }

    public void activateAll() {
        for (Satellite s : satellites) {
            s.activate();
        }
    }

    public String getName() {
        return name;
    }

    public List<Satellite> getSatellites() {
        return Collections.unmodifiableList(satellites);
    }
}
