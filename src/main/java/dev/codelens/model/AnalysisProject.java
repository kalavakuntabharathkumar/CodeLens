package dev.codelens.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "analysis_projects")
public class AnalysisProject {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 180)
    private String name;
    @Column(nullable = false, length = 500)
    private String sourcePath;
    private Instant analyzedAt = Instant.now();

    protected AnalysisProject() {}
    public AnalysisProject(String name, String sourcePath) { this.name = name; this.sourcePath = sourcePath; }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getSourcePath() { return sourcePath; }
    public Instant getAnalyzedAt() { return analyzedAt; }
}
