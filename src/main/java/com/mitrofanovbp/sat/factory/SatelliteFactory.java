package com.mitrofanovbp.sat.factory;

import com.mitrofanovbp.sat.domain.Satellite;

/**
 * Factory Method (GoF): abstract factory for creating satellites.
 * Concrete factories decide which concrete Satellite to instantiate.
 */
public abstract class SatelliteFactory {

    public final Satellite createSatellite(String name, double batteryLevel) {
        return createSatelliteWithParameter(name, batteryLevel, defaultParameter());
    }

    public abstract Satellite createSatelliteWithParameter(String name, double batteryLevel, double parameter);

    protected abstract double defaultParameter();
}
