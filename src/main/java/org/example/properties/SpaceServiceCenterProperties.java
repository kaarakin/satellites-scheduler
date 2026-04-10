package org.example.properties;

import lombok.Data;
import org.example.domains.mission.MissionTargetType;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties("app.space-center-service")
public class SpaceServiceCenterProperties(String url, List<ConfiguredMission> missions) {
    @Data
    public static class ConfiguredMission {
        private MissionTargetType targetType;
        private String constellationName;
        private String satelliteName;
        private String cron;
    }
}
