package com.mitrofanovbp.sat.domain;

public final class ImagingSatellite extends Satellite {

    private final double resolution;
    private int photosTaken;

    public ImagingSatellite(String name, SatelliteState state, EnergySystem energy, double resolution) {
        super(name, state, energy);
        this.resolution = resolution;
    }

    public void takePhoto() {
        photosTaken++;
    }

    @Override
    protected void doMission() {
        takePhoto();
    }

    @Override
    protected double missionEnergyCost() {
        return 15.0;
    }

    public double getResolution() {
        return resolution;
    }

    public int getPhotosTaken() {
        return photosTaken;
    }

    @Override
    public String getType() {
        return "IMAGING";
    }
}
