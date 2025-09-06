package com.jai.keyknox;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatchService {
    private final PatchRequestRepository patchRepo;

    public PatchService(PatchRequestRepository patchRepo){
        this.patchRepo = patchRepo;
    }

    @Transactional
    public PatchRequest request(RiskAssessment ra, String requestedBy){
        PatchRequest pr = new PatchRequest();
        pr.setRisk(ra);
        pr.setRequestedBy(requestedBy == null ? "ui-user@example.com" : requestedBy);
        pr.setStatus("REQUESTED");
        return patchRepo.save(pr);
    }
}
