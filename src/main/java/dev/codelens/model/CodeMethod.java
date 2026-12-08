package dev.codelens.model;

import jakarta.persistence.*;

@Entity
@Table(name = "code_methods", indexes = @Index(name = "idx_method_project", columnList = "projectId"))
public class CodeMethod {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long projectId;
    @Column(nullable = false) private String className;
    @Column(nullable = false) private String methodName;
    private int lineNumber;
    private boolean called;

    protected CodeMethod() {}
    public CodeMethod(Long projectId, String className, String methodName, int lineNumber, boolean called) {
        this.projectId = projectId; this.className = className; this.methodName = methodName;
        this.lineNumber = lineNumber; this.called = called;
    }
    public Long getId() { return id; }
    public Long getProjectId() { return projectId; }
    public String getClassName() { return className; }
    public String getMethodName() { return methodName; }
    public int getLineNumber() { return lineNumber; }
    public boolean isCalled() { return called; }
}
