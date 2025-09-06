package com.jai.keyknox;

import java.util.Set;

public class Dtos {
    public record CreateCve(String cveId, Double cvss, String description, String affectedProduct, Boolean knownExploited){}
    public record CreateApp(String name, String environment, String runtime, String region, DatasetSensitivity datasetSensitivity, Set<String> components){}
    public record AssessRisk(Long cveId, Long appId){}
    public record PatchReq(Long riskId, String requestedBy){}
}
