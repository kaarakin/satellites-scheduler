package org.example.domains.creation;

import org.example.domains.creation.params.SatelliteParam;

import java.util.List;

public record AddSatelliteRequest(String constellationName, List<SatelliteParam> satelliteParams) {}
