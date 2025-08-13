package com.mycompany.springboottomcatdeploy.api;

import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@Validated
@RequestMapping("/api/echo")
public class EchoController {

    public record EchoRequest(@NotBlank String message) {}

    @PostMapping
    public Map<String, Object> echo(@RequestBody @Validated EchoRequest req) {
        return Map.of("echo", req.message());
    }
}
