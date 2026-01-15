package com.example.testApp.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;


import java.util.HashMap;
import java.util.Map;

@Component
@ConfigurationProperties(prefix = "core-banking")
public class CoreBankingProperties {


    @Value("${core-banking}")
    private String accountMapping;
    private Map<String, AccountDetails> parsedMapping = new HashMap<>();
    private final ObjectMapper objectMapper = new ObjectMapper();


    @PostConstruct
    public void init() {
        if (accountMapping != null && !accountMapping.isEmpty()) {
            try {
                System.out.println("AccountMapping : "+accountMapping+"   "+accountMapping);
                // Parse JSON string to Map
                accountMapping = accountMapping.substring(1, accountMapping.length() - 1);
                System.out.println("AccountMapping : "+accountMapping+"   "+accountMapping);
                parsedMapping = objectMapper.readValue(
                        accountMapping,
                        objectMapper.getTypeFactory().constructMapType(
                                HashMap.class,
                                String.class,
                                AccountDetails.class
                        )
                );
                System.out.println("Parsed CIF Account Mapping:");
                parsedMapping.forEach((key, value) ->
                        System.out.println("CIF: " + key + " -> " + value)
                );
            } catch (Exception e) {
                throw new RuntimeException("Failed to parse CIF account mapping JSON", e);
            }
        }
    }

    public AccountDetails getAccountDetails(String cifNo) {
//        init();
        return parsedMapping.get(cifNo);
    }

    @Setter
    @Getter
    public static class AccountDetails {
        private String glCode;
        private String accntNo;

        // Default constructor required for Jackson
        public AccountDetails() {}

        public AccountDetails(String glCode, String accntNo) {
            this.glCode = glCode;
            this.accntNo = accntNo;
        }

        @Override
        public String toString() {
            return "AccountDetails{" +
                    "glCode='" + glCode + '\'' +
                    ", accntNo='" + accntNo + '\'' +
                    '}';
        }
    }
}