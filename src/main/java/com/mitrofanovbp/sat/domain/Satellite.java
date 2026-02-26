package com.mitrofanovbp.sat.domain;

import java.util.Objects;

/**
 * Base abstraction for all satellite types.
 */
public abstract class Satellite {

    protected final String name;
    protected final SatelliteState state;
    protected final EnergySystem energy;

    protected Satellite(String name, SatelliteState state, EnergySystem energy) {
        this.name = Objects.requireNonNull(name, "name");
        this.state = Objects.requireNonNull(state, "state");
        this.energy = Objects.requireNonNull(energy, "energy");
    }

    public boolean activate() {
        if (!energy.hasSufficientPower()) {
            state.setStatusMessage("LOW_POWER");
            return false;
        }
        return state.activate();
    }

    public final void performMission() {
        if (!state.isActive()) {
            state.setStatusMessage("CANNOT_RUN:INACTIVE");
            return;
        }
        if (!energy.consume(missionEnergyCost())) {
            state.setStatusMessage("CANNOT_RUN:INSUFFICIENT_ENERGY");
            return;
        }
        doMission();
        state.setStatusMessage("MISSION_OK");
    }

    protected abstract void doMission();

    protected double missionEnergyCost() {
        return 10.0;
    }

    public String getName() {
        return name;
    }

    public SatelliteState getState() {
        return state;
    }

    public EnergySystem getEnergy() {
        return energy;
    }

    public abstract String getType();
}
