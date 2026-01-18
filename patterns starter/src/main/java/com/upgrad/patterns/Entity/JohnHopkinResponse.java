package com.upgrad.patterns.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class JohnHopkinResponse {

    @JsonProperty("country")
    private String country;

    @JsonProperty("stats")
    private Stat stats;

    public String getCountry() {
        return country;
    }

    public Stat getStats() {
        return stats;
    }
}
