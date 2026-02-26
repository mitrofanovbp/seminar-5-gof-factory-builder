package com.mitrofanovbp.sat;

import com.mitrofanovbp.sat.domain.CommunicationSatellite;
import com.mitrofanovbp.sat.domain.EnergySystem;
import com.mitrofanovbp.sat.domain.ImagingSatellite;
import com.mitrofanovbp.sat.factory.CommunicationSatelliteFactory;
import com.mitrofanovbp.sat.factory.ImagingSatelliteFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactoryAndBuilderTest {

    @Test
    void communicationFactoryCreatesCorrectSubtypeAndParameter() {
        var factory = new CommunicationSatelliteFactory();
        var sat = factory.createSatelliteWithParameter("COMM-42", 55.0, 300.0);

        assertInstanceOf(CommunicationSatellite.class, sat);
        var comm = (CommunicationSatellite) sat;
        assertEquals("COMM-42", comm.getName());
        assertEquals(300.0, comm.getBandWidth(), 1e-9);
        assertEquals(55.0, comm.getEnergy().getBatteryLevel(), 1e-9);
    }

    @Test
    void imagingFactoryCreatesCorrectSubtypeAndParameter() {
        var factory = new ImagingSatelliteFactory();
        var sat = factory.createSatelliteWithParameter("IMG-7", 40.0, 0.75);

        assertInstanceOf(ImagingSatellite.class, sat);
        var img = (ImagingSatellite) sat;
        assertEquals("IMG-7", img.getName());
        assertEquals(0.75, img.getResolution(), 1e-9);
        assertEquals(40.0, img.getEnergy().getBatteryLevel(), 1e-9);
    }

    @Test
    void energySystemBuilderAppliesValidationAndClamping() {
        var energy = EnergySystem.builder()
                .minBattery(0.0)
                .maxBattery(100.0)
                .lowBatteryThreshold(20.0)
                .batteryLevel(150.0) // out of max -> must clamp
                .build();

        assertEquals(100.0, energy.getBatteryLevel(), 1e-9);
        assertTrue(energy.hasSufficientPower());
    }

    @Test
    void energySystemBuilderRejectsInvalidRanges() {
        assertThrows(IllegalArgumentException.class, () ->
                EnergySystem.builder()
                        .minBattery(50.0)
                        .maxBattery(10.0)
                        .build()
        );
    }
}
