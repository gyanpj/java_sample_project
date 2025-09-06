package com.jai.keyknox;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.Set;

@Service
public class IntegrationService {

    public record AwsContext(String accountId, String region, Set<String> components){}

    @Value("${integrations.tenable.api_key}") private String tenableKey;
    @Value("${integrations.snyk.token}") private String snykToken;
    @Value("${integrations.semgrep.token}") private String semgrepToken;
    @Value("${integrations.aws.access_key_id}") private String awsKey;
    @Value("${integrations.aws.secret_access_key}") private String awsSecret;
    @Value("${integrations.aws.region}") private String awsRegion;

    // DEMO: Mock lookups instead of actual API calls
    public AwsContext discoverAwsAppContext(String appName){
        return new AwsContext("111122223333", awsRegion, Set.of("nginx","openssl","postgres","java17"));
    }

    public boolean isKnownExploitedByFeeds(String cveId){
        // Pretend Tenable/Snyk/Semgrep say some are KEV
        return cveId.hashCode() % 3 == 0;
    }
}
