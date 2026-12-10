package com.lityang.facebuilder;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AiRequest(
        String description,
        @JsonProperty("reference_image") String referenceImage,
        double scale,
        String negative
) {}