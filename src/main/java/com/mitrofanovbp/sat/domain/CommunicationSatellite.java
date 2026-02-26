package com.mitrofanovbp.sat.domain;

public final class CommunicationSatellite extends Satellite {

    private final double bandWidth;

    public CommunicationSatellite(String name, SatelliteState state, EnergySystem energy, double bandWidth) {
        super(name, state, energy);
        this.bandWidth = bandWidth;
    }

    public void sendData() {
        // imitation of communications workload
    }

    @Override
    protected void doMission() {
        sendData();
    }

    @Override
    protected double missionEnergyCost() {
        return 12.0;
    }

    public double getBandWidth() {
        return bandWidth;
    }

    @Override
    public String getType() {
        return "COMMUNICATION";
    }
}
