package dev.codelens.parser;

import java.util.*;
import java.util.regex.*;

/**
 * A lightweight source scanner for demonstration and code-navigation tasks.
 * It intentionally does not claim to replace the Java compiler or a full AST.
 */
public class JavaSourceParser {
    private static final Pattern CLASS = Pattern.compile("\\bclass\\s+(\\w+)");
    private static final Pattern METHOD = Pattern.compile(
        "(?:public|protected|private|static|final|synchronized|\\s)+[\\w<>\\[\\], ?]+\\s+(\\w+)\\s*\\([^;{}]*\\)\\s*(?:throws\\s+[\\w, ]+)?\\s*\\{");
    private static final Set<String> KEYWORDS = Set.of("if","for","while","switch","catch","new","return","super","this","synchronized");

    public ParseResult parse(String source) {
        String clean = stripComments(source);
        Matcher classMatcher = CLASS.matcher(clean);
        String className = classMatcher.find() ? classMatcher.group(1) : "UnknownClass";
        List<MethodInfo> methods = new ArrayList<>();
        Matcher matcher = METHOD.matcher(clean);
        while (matcher.find()) {
            String name = matcher.group(1);
            if (!KEYWORDS.contains(name) && !name.equals(className)) {
                int line = 1;
                for (int i = 0; i < matcher.start(); i++) if (clean.charAt(i) == '\n') line++;
                methods.add(new MethodInfo(className, name, line));
            }
        }
        Set<String> methodNames = new HashSet<>();
        methods.forEach(m -> methodNames.add(m.name()));
        Set<String> called = new HashSet<>();
        List<CallInfo> calls = new ArrayList<>();
        Matcher callMatcher = Pattern.compile("\\b(\\w+)\\s*\\(").matcher(clean);
        while (callMatcher.find()) {
            String name = callMatcher.group(1);
            if (methodNames.contains(name)) {
                called.add(name);
                calls.add(new CallInfo(className, name));
            }
        }
        List<MethodInfo> updated = methods.stream()
            .map(m -> new MethodInfo(m.className(), m.name(), m.lineNumber(), called.contains(m.name())))
            .toList();
        return new ParseResult(className, updated, calls);
    }

    private String stripComments(String source) {
        return source.replaceAll("(?s)/\\*.*?\\*/", " ")
                     .replaceAll("(?m)//.*$", " ");
    }

    public record MethodInfo(String className, String name, int lineNumber, boolean called) {
        public MethodInfo(String className, String name, int lineNumber) { this(className, name, lineNumber, false); }
    }
    public record CallInfo(String caller, String callee) {}
    public record ParseResult(String className, List<MethodInfo> methods, List<CallInfo> calls) {}
}
