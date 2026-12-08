package com.axonivy.connector.skribble;

import java.io.IOException;
import java.time.Instant;

import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.client.ClientRequestContext;
import jakarta.ws.rs.client.ClientRequestFilter;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Feature;
import jakarta.ws.rs.core.FeatureContext;
import jakarta.ws.rs.core.MediaType;

import com.auth0.jwt.JWT;
import com.skribble.api.v2.client.AccessLoginBody;

import ch.ivyteam.ivy.environment.Ivy;
import ch.ivyteam.ivy.rest.client.feature.FeatureConfig;

public class SkribbleAuthFeature implements Feature {

  private static final String REST_CLIENT_NAME = "Skribble";

  @Override
  public boolean configure(FeatureContext context) {
    context.register(new AuthFilter(), Priorities.AUTHENTICATION);
    return true;
  }

  private static class AuthFilter implements ClientRequestFilter {

    private static final String SKRIBBLE_AUTH_SESSION_TOKEN = "skribble.auth.sessionToken";

    @Override
    public void filter(ClientRequestContext ctxt) throws IOException {
      if (ctxt.getUri().toASCIIString().contains("/login")) {
        return;
      }

      var attributeValue = Ivy.session().getAttribute(SKRIBBLE_AUTH_SESSION_TOKEN);
      String sessionToken = null;
      if (attributeValue != null) {
        sessionToken = attributeValue.toString();
        var decoded = new JWT().decodeJwt(sessionToken);
        var expiry = decoded.getExpiresAtAsInstant();
        if (expiry.isBefore(Instant.now())) {
          sessionToken = null;
        }
      }

      if (sessionToken == null) {
        sessionToken = login(ctxt);
        Ivy.session().setAttribute(SKRIBBLE_AUTH_SESSION_TOKEN, sessionToken);
      }
      ctxt.getHeaders().putSingle("Authorization", "Bearer " + sessionToken);
    }

    private String login(ClientRequestContext ctxt) {

      var config = FeatureConfig.of(ctxt.getConfiguration(), SkribbleAuthFeature.class);
      String key = config.readMandatory("AUTH.key");

      var login = new AccessLoginBody();
      login.setApiKey(key);
      login.setUsername(config.readMandatory("AUTH.username"));

      return Ivy.rest().client(REST_CLIENT_NAME)
              .path("v2/access/login")
              .request().post(Entity.entity(login, MediaType.APPLICATION_JSON), String.class);
    }
  }
}
