package com.jai.keyknox;

import jakarta.persistence.*;
import java.util.Set;

@Entity
public class ApplicationContext {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String environment; // dev, staging, prod
    private String runtime;     // java11, python3.11, go1.22, etc.
    private String region;      // e.g., aws region

    @Enumerated(EnumType.STRING)
    private DatasetSensitivity datasetSensitivity;

    @ElementCollection
    private Set<String> components; // e.g., ["nginx","openssl","postgres","django"]

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public String getName(){return name;}
    public void setName(String name){this.name=name;}

    public String getEnvironment(){return environment;}
    public void setEnvironment(String environment){this.environment=environment;}

    public String getRuntime(){return runtime;}
    public void setRuntime(String runtime){this.runtime=runtime;}

    public String getRegion(){return region;}
    public void setRegion(String region){this.region=region;}

    public DatasetSensitivity getDatasetSensitivity(){return datasetSensitivity;}
    public void setDatasetSensitivity(DatasetSensitivity ds){this.datasetSensitivity=ds;}

    public Set<String> getComponents(){return components;}
    public void setComponents(Set<String> components){this.components=components;}
}
