package com.example.weather;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.net.URI;
import java.util.Optional;

@Path("/activity")
public class ActivityResource {

    @Inject
    ActivityService activityService;

    @ConfigProperty(name = "weather-api/mp-rest/url")
    Optional<String> weatherApiUrl = Optional.empty();

    @ConfigProperty(name = "mcp-api/mp-rest/url")
    Optional<String> mcpApiUrl = Optional.empty();

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String getRecommendation(
            @QueryParam("lat") double lat,
            @QueryParam("lon") double lon) {
        return activityService.getRecommendation(lat, lon);
    }

    /**
     * Returns READY when required external service endpoints are configured.
     */
    @GET
    @Path("/status")
    @Produces(MediaType.TEXT_PLAIN)
    public String getStatus() {
        return isConfigured(weatherApiUrl) && isConfigured(mcpApiUrl) ? "READY" : "NOT_CONFIGURED";
    }

    private boolean isConfigured(Optional<String> value) {
        if (value.isEmpty()) {
            return false;
        }

        String configuredUrl = value.get().trim();
        if (configuredUrl.isEmpty()) {
            return false;
        }

        try {
            URI uri = URI.create(configuredUrl);
            String scheme = uri.getScheme();
            return uri.getHost() != null && ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme));
        } catch (IllegalArgumentException exception) {
            return false;
        }
    }
}
