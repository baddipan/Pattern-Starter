package com.upgrad.patterns.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DiseaseShResponse {

    @JsonProperty("country")
    private String country;

    @JsonProperty("cases")
    private Float cases;

    @JsonProperty("todayCases")
    private Integer todayCases;

    public String getCountry() {
        return country;
    }

    public Float getCases() {
        return cases;
    }

    public Integer getTodayCases() {
        return todayCases;
    }
}
