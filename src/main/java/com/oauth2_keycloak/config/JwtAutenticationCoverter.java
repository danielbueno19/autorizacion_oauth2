package com.oauth2_keycloak.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimNames;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Stream;

@Component
public class JwtAutenticationCoverter implements Converter<Jwt, AbstractAuthenticationToken> {

    @Value("${jwt.oauth.coverter.resource-id}")
    private String resourceId;

    @Value("${jwt.oauth.coverter.principal-atribute}")
    private String preferredUsername;

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        JwtGrantedAuthoritiesConverter authoritiesConverter = new JwtGrantedAuthoritiesConverter();

        Collection<GrantedAuthority> authorityCollection = Stream
                .concat( authoritiesConverter.convert(jwt).stream(), extraerRol(jwt).stream())
                .toList();

        return new JwtAuthenticationToken(jwt, authorityCollection, getPrincipalName(jwt));
    }

    @SuppressWarnings("unchecked")
    private Collection<? extends GrantedAuthority> extraerRol(Jwt jwt) {
        Map<String, Object> resourceAccess = jwt.getClaim("resource_access");

        if (resourceAccess == null) {
            return Collections.emptyList();
        }

        Map<String, Object> resource = (Map<String, Object>) resourceAccess.get(resourceId);
        if (resource == null) {
            return Collections.emptyList();
        }

        Collection<String> roles = (Collection<String>) resource.get("roles");
        if (roles == null) {
            return Collections.emptyList();
        }

        return roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                .toList();
    }


    private String getPrincipalName(Jwt jwt) {
        String claimName = JwtClaimNames.SUB;

        if(preferredUsername != null){
            claimName = preferredUsername;
        }
        return jwt.getClaim(claimName);
    }
}
