package org.example.domains.mission;

public record MissionRequest(MissionTargetType targetType, String constellationName, String satelliteName) {}
