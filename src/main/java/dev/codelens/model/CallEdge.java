package dev.codelens.model;

import jakarta.persistence.*;

@Entity
@Table(name = "call_edges")
public class CallEdge {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long projectId;
    private String caller;
    private String callee;
    protected CallEdge() {}
    public CallEdge(Long projectId, String caller, String callee) {
        this.projectId = projectId; this.caller = caller; this.callee = callee;
    }
    public Long getId() { return id; }
    public Long getProjectId() { return projectId; }
    public String getCaller() { return caller; }
    public String getCallee() { return callee; }
}
