package com.mitrofanovbp.sat;

import com.mitrofanovbp.sat.domain.Satellite;
import com.mitrofanovbp.sat.factory.CommunicationSatelliteFactory;
import com.mitrofanovbp.sat.factory.ImagingSatelliteFactory;
import com.mitrofanovbp.sat.repository.ConstellationRepository;
import com.mitrofanovbp.sat.service.SpaceOperationCenterService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    public ConstellationRepository constellationRepository() {
        return new ConstellationRepository();
    }

    @Bean
    public SpaceOperationCenterService spaceOperationCenterService(ConstellationRepository repo) {
        return new SpaceOperationCenterService(repo);
    }

    @Bean
    public CommandLineRunner demo(SpaceOperationCenterService soc) {
        return args -> {
            soc.createAndSaveConstellation("Alpha");

            var commFactory = new CommunicationSatelliteFactory();
            var imgFactory = new ImagingSatelliteFactory();

            Satellite comm1 = commFactory.createSatelliteWithParameter("COMM-1", 80.0, 250.0);
            Satellite img1 = imgFactory.createSatelliteWithParameter("IMG-1", 60.0, 1.5);

            soc.addSatelliteToConstellation("Alpha", comm1);
            soc.addSatelliteToConstellation("Alpha", img1);

            soc.activateAllSatellites("Alpha");
            soc.executeConstellationMission("Alpha");

            System.out.println(soc.showConstellationStatus("Alpha"));
        };
    }
}
