package org.example.Studentpredictor;


import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PredictionController {
    private final PredictionService service;

    public PredictionController(PredictionService service) {
        this.service = service;
    }

    @PostMapping("/predict")
    public Map<String, String> predict(@Valid @RequestBody PredictRequest request) throws Exception{
        return Map.of("grade", service.predict(request));
    }


}
