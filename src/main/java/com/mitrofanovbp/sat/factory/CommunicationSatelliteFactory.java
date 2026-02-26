package com.mitrofanovbp.sat.factory;

import com.mitrofanovbp.sat.domain.CommunicationSatellite;
import com.mitrofanovbp.sat.domain.EnergySystem;
import com.mitrofanovbp.sat.domain.Satellite;
import com.mitrofanovbp.sat.domain.SatelliteState;

public final class CommunicationSatelliteFactory extends SatelliteFactory {

    @Override
    public Satellite createSatelliteWithParameter(String name, double batteryLevel, double bandWidth) {
        var energy = EnergySystem.builder()
                .batteryLevel(batteryLevel)
                .build();

        var state = new SatelliteState(false, "CREATED");
        return new CommunicationSatellite(name, state, energy, bandWidth);
    }

    @Override
    protected double defaultParameter() {
        return 100.0; // default bandwidth
    }
}
