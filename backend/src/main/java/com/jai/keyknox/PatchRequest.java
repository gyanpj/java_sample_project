package com.jai.keyknox;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class PatchRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    private RiskAssessment risk;

    private String status = "REQUESTED"; // REQUESTED -> APPROVED -> APPLIED -> FAILED

    private String requestedBy = "ui-user@example.com";

    private Instant requestedAt = Instant.now();

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public RiskAssessment getRisk(){return risk;}
    public void setRisk(RiskAssessment risk){this.risk=risk;}

    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}

    public String getRequestedBy(){return requestedBy;}
    public void setRequestedBy(String requestedBy){this.requestedBy=requestedBy;}

    public Instant getRequestedAt(){return requestedAt;}
    public void setRequestedAt(Instant requestedAt){this.requestedAt=requestedAt;}
}
