package org.example.services;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.clients.SpaceOperationClient;
import org.example.domains.mission.MissionRequest;
import org.example.properties.SpaceServiceCenterProperties;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ConfiguredMissionScheduler {
    private final SpaceOperationClient spaceClient;
    private final SpaceServiceCenterProperties properties;
    private final TaskScheduler taskScheduler;

    @PostConstruct
    public void init() {
        for (SpaceServiceCenterProperties.ConfiguredMission config : properties.missions()) {
            MissionRequest request = new MissionRequest(
                    config.getTargetType(),
                    config.getConstellationName(),
                    config.getSatelliteName()
            );
            taskScheduler.schedule(
                    () -> {
                        try {
                            spaceClient.executeMission(request);
                            log.info("Выполнена миссия по расписанию: {}", request);
                        } catch (Exception e) {
                            log.error("Ошибка в запланированной миссии: {}", e.getMessage());
                        }
                    },
                    new CronTrigger(config.getCron())
            );
            log.info("Запланированная миссия {} с cron '{}'", request,  config.getCron());
        }
    }
}
