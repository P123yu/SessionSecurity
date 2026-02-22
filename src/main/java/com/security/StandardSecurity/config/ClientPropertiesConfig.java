package com.security.StandardSecurity.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@ConfigurationProperties(prefix = "oauth2")
@Component
@Getter
@Setter
public class ClientPropertiesConfig {
    private long tokenExpirationMin;
    private List<Client> clients = new ArrayList<>();

    @Getter @Setter
    public static class Client {
        private String clientId;
        private List<String> redirectUris = new ArrayList<>();
        private List<String> postLogoutUris = new ArrayList<>();
//        private List<String> frontChannelLogoutUri = new ArrayList<>();
        private List<String> scopes = new ArrayList<>();
    }
}

