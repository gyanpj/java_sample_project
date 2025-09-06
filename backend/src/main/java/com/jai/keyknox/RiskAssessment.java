package com.jai.keyknox;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class RiskAssessment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    private Cve cve;

    @ManyToOne(optional=false)
    private ApplicationContext app;

    private double riskScore; // 0-100

    private String rationale;

    private Instant assessedAt = Instant.now();

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public Cve getCve(){return cve;}
    public void setCve(Cve cve){this.cve=cve;}

    public ApplicationContext getApp(){return app;}
    public void setApp(ApplicationContext app){this.app=app;}

    public double getRiskScore(){return riskScore;}
    public void setRiskScore(double riskScore){this.riskScore=riskScore;}

    public String getRationale(){return rationale;}
    public void setRationale(String rationale){this.rationale=rationale;}

    public Instant getAssessedAt(){return assessedAt;}
    public void setAssessedAt(Instant assessedAt){this.assessedAt=assessedAt;}
}
