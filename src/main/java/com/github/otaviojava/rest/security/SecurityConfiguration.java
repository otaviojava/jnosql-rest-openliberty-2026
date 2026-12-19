package com.github.otaviojava.rest.security;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.authentication.mechanism.http
        .BasicAuthenticationMechanismDefinition;
import jakarta.security.enterprise.identitystore
        .InMemoryIdentityStoreDefinition;
import jakarta.security.enterprise.identitystore
        .InMemoryIdentityStoreDefinition.Credentials;

@ApplicationScoped
@BasicAuthenticationMechanismDefinition
@InMemoryIdentityStoreDefinition({
        @Credentials(
                callerName = "editor",
                password = "editor123",
                groups = {"EDITOR"}
        ),
        @Credentials(
                callerName = "admin",
                password = "admin123",
                groups = {"ADMIN"}
        )
})
public class SecurityConfiguration {
}