package com.jai.keyknox;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RiskService {
    private final RiskAssessmentRepository riskRepo;
    private final IntegrationService integrations;

    public RiskService(RiskAssessmentRepository riskRepo, IntegrationService integrations) {
        this.riskRepo = riskRepo;
        this.integrations = integrations;
    }

    // Simple demonstrative risk scoring model (0-100)
    // risk = normalized(cvss) * weights + bonuses for known exploited + sensitive data
    @Transactional
    public RiskAssessment assess(Cve cve, ApplicationContext app){
        double cvss = cve.getCvss() == null ? 0.0 : cve.getCvss();
        double base = (cvss / 10.0) * 70.0; // up to 70 points
        double sensitiveBoost = switch (app.getDatasetSensitivity()){
            case PUBLIC -> 0;
            case INTERNAL -> 5;
            case CONFIDENTIAL -> 15;
            case RESTRICTED -> 25;
        };
        boolean exploited = cve.isKnownExploited() || integrations.isKnownExploitedByFeeds(cve.getCveId());
        double exploitBoost = exploited ? 15 : 0;

        boolean inStack = app.getComponents() != null && app.getComponents().stream()
                .anyMatch(c -> c.equalsIgnoreCase(cve.getAffectedProduct()));
        double relevanceBoost = inStack ? 10 : -10; // penalize if not applicable

        double score = Math.max(0, Math.min(100, base + sensitiveBoost + exploitBoost + relevanceBoost));

        RiskAssessment ra = new RiskAssessment();
        ra.setCve(cve);
        ra.setApp(app);
        ra.setRiskScore(score);
        ra.setRationale(String.format(
            "Base %.1f (CVSS %.1f) + Sensitivity %s + Exploited %b + Relevance %b",
            base, cvss, app.getDatasetSensitivity(), exploited, inStack
        ));
        return riskRepo.save(ra);
    }
}
