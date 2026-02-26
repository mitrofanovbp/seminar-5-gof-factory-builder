package com.mitrofanovbp.sat.domain;

import java.util.Objects;

/**
 * Simple state holder for a satellite.
 * In later seminars this can be evolved into a full State GoF pattern.
 */
public final class SatelliteState {

    private boolean active;
    private String statusMessage;

    public SatelliteState(boolean active, String statusMessage) {
        this.active = active;
        this.statusMessage = Objects.requireNonNullElse(statusMessage, "");
    }

    public boolean activate() {
        this.active = true;
        this.statusMessage = "ACTIVE";
        return true;
    }

    public void deactivate() {
        this.active = false;
        this.statusMessage = "INACTIVE";
    }

    public boolean isActive() {
        return active;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = Objects.requireNonNullElse(statusMessage, "");
    }
}
