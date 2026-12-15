# Parser limitations and validation checklist

- The scanner recognizes ordinary class and method declarations; it does not resolve Java symbols.
- Calls are matched by method name and can produce false positives when methods share names.
- The scan operates on a directory visible to the server process. Restrict that access in deployments.
- To validate an unused-method result, search for reflection, framework callbacks, test references, and calls in other modules.
- A compiler-backed AST and symbol solver are the recommended next step for repository-scale analysis.
