package com.jai.keyknox;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patches")
@CrossOrigin(origins = "*")
public class PatchController {
    private final PatchRequestRepository patchRepo;
    private final RiskAssessmentRepository riskRepo;
    private final PatchService patchService;

    public PatchController(PatchRequestRepository patchRepo, RiskAssessmentRepository riskRepo, PatchService patchService){
        this.patchRepo = patchRepo; this.riskRepo = riskRepo; this.patchService = patchService;
    }

    @GetMapping public List<PatchRequest> all(){ return patchRepo.findAll(); }

    @PostMapping
    public PatchRequest request(@RequestBody Dtos.PatchReq dto){
        var risk = riskRepo.findById(dto.riskId()).orElseThrow();
        return patchService.request(risk, dto.requestedBy());
    }
}
