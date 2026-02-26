package com.mitrofanovbp.sat.repository;

import com.mitrofanovbp.sat.domain.SatelliteConstellation;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class ConstellationRepository {

    private final Map<String, SatelliteConstellation> constellations = new ConcurrentHashMap<>();

    public void addConstellation(SatelliteConstellation constellation) {
        constellations.put(constellation.getName(), constellation);
    }

    public SatelliteConstellation getConstellation(String constellationName) {
        var c = constellations.get(constellationName);
        if (c == null) {
            throw new IllegalArgumentException("Constellation not found: " + constellationName);
        }
        return c;
    }

    public Collection<SatelliteConstellation> getAllConstellations() {
        return Collections.unmodifiableCollection(constellations.values());
    }

    public boolean containsConstellation(String constellationName) {
        return constellations.containsKey(constellationName);
    }

    public void removeConstellation(String constellationName) {
        constellations.remove(constellationName);
    }
}
