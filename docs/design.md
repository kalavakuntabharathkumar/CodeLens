# Design notes

The controller validates the incoming request and delegates filesystem work to `AnalysisService`. The service creates an analysis record, walks the requested directory, and stores parser output through Spring Data repositories.

The parser is intentionally isolated from persistence so it can be tested with short source strings. The call graph currently stores method-name relationships within a discovered class. For a production parser, replace the scanner with JavaParser or the Eclipse JDT AST and resolve symbols across packages.
