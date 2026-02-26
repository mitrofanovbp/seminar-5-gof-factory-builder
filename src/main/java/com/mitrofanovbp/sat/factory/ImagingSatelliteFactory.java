package com.mitrofanovbp.sat.factory;

import com.mitrofanovbp.sat.domain.EnergySystem;
import com.mitrofanovbp.sat.domain.ImagingSatellite;
import com.mitrofanovbp.sat.domain.Satellite;
import com.mitrofanovbp.sat.domain.SatelliteState;

public final class ImagingSatelliteFactory extends SatelliteFactory {

    @Override
    public Satellite createSatelliteWithParameter(String name, double batteryLevel, double resolution) {
        var energy = EnergySystem.builder()
                .batteryLevel(batteryLevel)
                .build();

        var state = new SatelliteState(false, "CREATED");
        return new ImagingSatellite(name, state, energy, resolution);
    }

    @Override
    protected double defaultParameter() {
        return 1.0; // default resolution
    }
}
