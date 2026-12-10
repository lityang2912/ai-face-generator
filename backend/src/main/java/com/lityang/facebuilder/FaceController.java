package com.lityang.facebuilder;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/faces")
public class FaceController {

    private final AiClient aiClient;

    public FaceController(AiClient aiClient) {
        this.aiClient = aiClient;
    }

    @PostMapping("/generate")
    public AiResponse generate(@RequestBody AiRequest request) {
        return new AiResponse(aiClient.generate(request));
    }
}