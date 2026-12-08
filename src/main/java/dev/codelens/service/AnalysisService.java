package dev.codelens.service;

import dev.codelens.model.*;
import dev.codelens.parser.JavaSourceParser;
import dev.codelens.repo.*;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

@Service
public class AnalysisService {
    private final ProjectRepository projects;
    private final MethodRepository methods;
    private final CallEdgeRepository edges;
    private final JavaSourceParser parser = new JavaSourceParser();

    public AnalysisService(ProjectRepository projects, MethodRepository methods, CallEdgeRepository edges) {
        this.projects = projects; this.methods = methods; this.edges = edges;
    }

    @Transactional
    public AnalysisProject analyze(String name, String directory) throws IOException {
        Path root = Path.of(directory).toAbsolutePath().normalize();
        if (!Files.isDirectory(root)) throw new IllegalArgumentException("Source directory does not exist");
        AnalysisProject project = projects.save(new AnalysisProject(name, root.toString()));
        try (var paths = Files.walk(root)) {
            for (Path file : paths.filter(p -> p.toString().endsWith(".java")).toList()) {
                String source = Files.readString(file);
                var result = parser.parse(source);
                for (var method : result.methods()) {
                    methods.save(new CodeMethod(project.getId(), method.className(), method.name(),
                        method.lineNumber(), method.called()));
                }
                for (var call : result.calls()) {
                    edges.save(new CallEdge(project.getId(), call.caller(), call.callee()));
                }
            }
        }
        return project;
    }

    @Cacheable("projectMethods")
    public List<CodeMethod> getMethods(Long projectId) {
        return methods.findByProjectId(projectId);
    }
    public List<CallEdge> getCalls(Long projectId) { return edges.findByProjectId(projectId); }
    public List<CodeMethod> getUnused(Long projectId) {
        return getMethods(projectId).stream().filter(m -> !m.isCalled()).toList();
    }
    public List<AnalysisProject> getProjects() { return projects.findAll(); }
    public Optional<AnalysisProject> getProject(Long id) { return projects.findById(id); }
}
