package com.jai.keyknox;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Cve {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true)
    private String cveId; // e.g., CVE-2024-12345

    private Double cvss;  // base CVSS v3.1 score (0-10)

    private String description;

    private String affectedProduct; // e.g., 'openssl', 'django', etc.

    private boolean knownExploited;

    // getters/setters
    public Long getId() {return id;}
    public void setId(Long id){this.id=id;}

    public String getCveId(){return cveId;}
    public void setCveId(String cveId){this.cveId=cveId;}

    public Double getCvss(){return cvss;}
    public void setCvss(Double cvss){this.cvss=cvss;}

    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}

    public String getAffectedProduct(){return affectedProduct;}
    public void setAffectedProduct(String affectedProduct){this.affectedProduct=affectedProduct;}

    public boolean isKnownExploited(){return knownExploited;}
    public void setKnownExploited(boolean v){this.knownExploited=v;}
}
