import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

final class ExpressionCaseFile {
    record Case(String id, String expression, String expected) {}

    // This file is provided by the instructor — do not modify it.
    // It loads the public test cases from a JSON file so they are easy to read.
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private final Map<Character, Integer> values;
    private final Map<String, Case> convertCases;
    private final Map<String, Case> evalCases;

    private ExpressionCaseFile(Map<Character, Integer> values,
                               Map<String, Case> convertCases,
                               Map<String, Case> evalCases) {
        this.values = values;
        this.convertCases = convertCases;
        this.evalCases = evalCases;
    }

    static ExpressionCaseFile load(String resourcePath) {
        try (InputStream input = ExpressionCaseFile.class.getResourceAsStream(resourcePath)) {
            if (input == null) {
                throw new IllegalArgumentException("Missing resource: " + resourcePath);
            }

            Root root = OBJECT_MAPPER.readValue(input, Root.class);
            return new ExpressionCaseFile(toCharMap(root.vars), toCaseMap(root.convert), toCaseMap(root.eval));
        } catch (IOException ex) {
            throw new RuntimeException("Unable to load case file: " + resourcePath, ex);
        }
    }

    Case convert(String id) {
        return getCase(convertCases, id);
    }

    Case eval(String id) {
        return getCase(evalCases, id);
    }

    Map<Character, Integer> values() {
        return values;
    }

    private static Map<Character, Integer> toCharMap(Map<String, Integer> vars) {
        Map<Character, Integer> mapped = new LinkedHashMap<>();
        if (vars == null) {
            return mapped;
        }
        for (Map.Entry<String, Integer> entry : vars.entrySet()) {
            if (entry.getKey() == null || entry.getKey().length() != 1) {
                throw new IllegalArgumentException("Bad variable name: " + entry.getKey());
            }
            mapped.put(entry.getKey().charAt(0), entry.getValue());
        }
        return mapped;
    }

    private static Map<String, Case> toCaseMap(List<CaseEntry> entries) {
        Map<String, Case> mapped = new LinkedHashMap<>();
        if (entries == null) {
            return mapped;
        }
        for (CaseEntry entry : entries) {
            mapped.put(entry.id, new Case(entry.id, entry.expr, entry.expected));
        }
        return mapped;
    }

    private static Case getCase(Map<String, Case> cases, String id) {
        Case found = cases.get(id);
        if (found == null) {
            throw new IllegalArgumentException("Unknown case id: " + id);
        }
        return found;
    }

    private static final class Root {
        public Map<String, Integer> vars;
        public List<CaseEntry> convert;
        public List<CaseEntry> eval;
    }

    private static final class CaseEntry {
        public String id;
        public String expr;
        public String expected;
    }
}