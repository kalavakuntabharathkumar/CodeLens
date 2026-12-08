package dev.codelens.api;

import dev.codelens.model.AnalysisProject;
import dev.codelens.service.AnalysisService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("/api")
public class AnalysisController {
    private final AnalysisService service;
    public AnalysisController(AnalysisService service) { this.service = service; }

    @PostMapping("/analyses")
    public ResponseEntity<?> analyze(@RequestBody AnalyzeRequest request) throws IOException {
        if (request.name() == null || request.name().isBlank() ||
            request.sourcePath() == null || request.sourcePath().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "name and sourcePath are required"));
        }
        try { return ResponseEntity.status(HttpStatus.CREATED).body(service.analyze(request.name(), request.sourcePath())); }
        catch (IllegalArgumentException ex) { return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage())); }
    }
    @GetMapping("/analyses") public List<AnalysisProject> projects() { return service.getProjects(); }
    @GetMapping("/analyses/{id}") public ResponseEntity<?> project(@PathVariable Long id) {
        return service.getProject(id).<ResponseEntity<?>>map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/analyses/{id}/methods") public List<?> methods(@PathVariable Long id) { return service.getMethods(id); }
    @GetMapping("/analyses/{id}/calls") public List<?> calls(@PathVariable Long id) { return service.getCalls(id); }
    @GetMapping("/analyses/{id}/unused") public List<?> unused(@PathVariable Long id) { return service.getUnused(id); }

    public record AnalyzeRequest(String name, String sourcePath) {}
}
