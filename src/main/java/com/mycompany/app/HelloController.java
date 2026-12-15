package com.mycompany.app;

import java.net.InetAddress;
import java.time.Instant;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Value("${app.version:1.0.0}")
    private String version;

    // GET /api/hello?name=Thang
    @GetMapping("/api/hello")
    public Map<String, String> hello(@RequestParam(defaultValue = "World") String name) {
        return Map.of("message", "Hello, " + name + "!");
    }

    // GET /api/info -> shows which pod served the request (useful in K8s)
    @GetMapping("/api/info")
    public Map<String, String> info() throws Exception {
        return Map.of(
                "app", "simple-java-maven-app",
                "version", version,
                "hostname", InetAddress.getLocalHost().getHostName(),
                "time", Instant.now().toString());
    }

    // GET /api/add?a=2&b=3
    @GetMapping("/api/add")
    public Map<String, Integer> add(@RequestParam int a, @RequestParam int b) {
        return Map.of("result", Calculator.add(a, b));
    }
}
