package com.jai.keyknox;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner initData(CveRepository cveRepo, ApplicationContextRepository appRepo){
        return args -> {
            if (cveRepo.count()==0){
                Cve c1 = new Cve(); c1.setCveId("CVE-2024-12345"); c1.setCvss(9.8); c1.setDescription("RCE in OpenSSL"); c1.setAffectedProduct("openssl"); c1.setKnownExploited(true);
                Cve c2 = new Cve(); c2.setCveId("CVE-2025-11111"); c2.setCvss(7.5); c2.setDescription("Privilege escalation in Linux Kernel"); c2.setAffectedProduct("linux"); c2.setKnownExploited(false);
                cveRepo.save(c1); cveRepo.save(c2);
            }
            if (appRepo.count()==0){
                ApplicationContext a1 = new ApplicationContext();
                a1.setName("payments-api"); a1.setEnvironment("prod"); a1.setRuntime("java17"); a1.setRegion("us-west-2");
                a1.setDatasetSensitivity(DatasetSensitivity.RESTRICTED);
                a1.setComponents(Set.of("nginx","openssl","postgres","java17"));
                appRepo.save(a1);

                ApplicationContext a2 = new ApplicationContext();
                a2.setName("marketing-site"); a2.setEnvironment("staging"); a2.setRuntime("node20"); a2.setRegion("us-east-1");
                a2.setDatasetSensitivity(DatasetSensitivity.PUBLIC);
                a2.setComponents(Set.of("nginx","node","nextjs"));
                appRepo.save(a2);
            }
        };
    }
}
