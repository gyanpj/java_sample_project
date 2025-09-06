package com.jai.keyknox;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/risks")
@CrossOrigin(origins = "*")
public class RiskController {
    private final RiskAssessmentRepository riskRepo;
    private final CveRepository cveRepo;
    private final ApplicationContextRepository appRepo;
    private final RiskService riskService;

    public RiskController(RiskAssessmentRepository riskRepo, CveRepository cveRepo,
                          ApplicationContextRepository appRepo, RiskService riskService){
        this.riskRepo = riskRepo; this.cveRepo = cveRepo; this.appRepo = appRepo; this.riskService = riskService;
    }

    @GetMapping public List<RiskAssessment> all(){ return riskRepo.findAll(); }

    @PostMapping("/assess")
    public RiskAssessment assess(@RequestBody Dtos.AssessRisk dto){
        var cve = cveRepo.findById(dto.cveId()).orElseThrow();
        var app = appRepo.findById(dto.appId()).orElseThrow();
        return riskService.assess(cve, app);
    }
}
