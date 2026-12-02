package br.projeto.restsd.client;

import java.util.*;

public final class SimpleJson {
    private SimpleJson() {}

    public static Object parse(String json) {
        return new Parser(json).parseValue();
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> asObject(Object o) { return (Map<String, Object>) o; }
    @SuppressWarnings("unchecked")
    public static List<Object> asArray(Object o) { return (List<Object>) o; }
    public static String asString(Object o) { return o == null ? null : String.valueOf(o); }
    public static int asInt(Object o, int def) {
        if (o instanceof Number) return ((Number) o).intValue();
        try { return o == null ? def : Integer.parseInt(String.valueOf(o)); } catch (Exception e) { return def; }
    }
    public static long asLong(Object o, long def) {
        if (o instanceof Number) return ((Number) o).longValue();
        try { return o == null ? def : Long.parseLong(String.valueOf(o)); } catch (Exception e) { return def; }
    }
    public static double asDouble(Object o, double def) {
        if (o instanceof Number) return ((Number) o).doubleValue();
        try { return o == null ? def : Double.parseDouble(String.valueOf(o)); } catch (Exception e) { return def; }
    }

    private static final class Parser {
        private final String s;
        private int i;

        Parser(String s) { this.s = s; this.i = 0; }

        Object parseValue() {
            skipWs();
            if (i >= s.length()) throw err("fim inesperado");
            char c = s.charAt(i);
            if (c == '{') return parseObject();
            if (c == '[') return parseArray();
            if (c == '"') return parseString();
            if (c == 't') { consume("true"); return Boolean.TRUE; }
            if (c == 'f') { consume("false"); return Boolean.FALSE; }
            if (c == 'n') { consume("null"); return null; }
            if (c == '-' || Character.isDigit(c)) return parseNumber();
            throw err("valor inválido em '" + c + "'");
        }

        private Map<String, Object> parseObject() {
            Map<String, Object> map = new LinkedHashMap<>();
            expect('{'); skipWs();
            if (peek('}')) { i++; return map; }
            while (true) {
                skipWs();
                String key = parseString();
                skipWs(); expect(':');
                Object val = parseValue();
                map.put(key, val);
                skipWs();
                if (peek('}')) { i++; break; }
                expect(',');
            }
            return map;
        }

        private List<Object> parseArray() {
            List<Object> list = new ArrayList<>();
            expect('['); skipWs();
            if (peek(']')) { i++; return list; }
            while (true) {
                Object val = parseValue();
                list.add(val);
                skipWs();
                if (peek(']')) { i++; break; }
                expect(',');
            }
            return list;
        }

        private String parseString() {
            expect('"');
            StringBuilder sb = new StringBuilder();
            while (i < s.length()) {
                char c = s.charAt(i++);
                if (c == '"') return sb.toString();
                if (c == '\\') {
                    if (i >= s.length()) throw err("escape inválido");
                    char e = s.charAt(i++);
                    switch (e) {
                        case '"': sb.append('"'); break;
                        case '\\': sb.append('\\'); break;
                        case '/': sb.append('/'); break;
                        case 'b': sb.append('\b'); break;
                        case 'f': sb.append('\f'); break;
                        case 'n': sb.append('\n'); break;
                        case 'r': sb.append('\r'); break;
                        case 't': sb.append('\t'); break;
                        case 'u':
                            if (i + 4 > s.length()) throw err("unicode inválido");
                            sb.append((char) Integer.parseInt(s.substring(i, i + 4), 16));
                            i += 4; break;
                        default: throw err("escape desconhecido: \\" + e);
                    }
                } else {
                    sb.append(c);
                }
            }
            throw err("string não terminada");
        }

        private Number parseNumber() {
            int start = i;
            if (peek('-')) i++;
            while (i < s.length() && Character.isDigit(s.charAt(i))) i++;
            boolean frac = false;
            if (i < s.length() && s.charAt(i) == '.') { frac = true; i++; while (i < s.length() && Character.isDigit(s.charAt(i))) i++; }
            if (i < s.length() && (s.charAt(i) == 'e' || s.charAt(i) == 'E')) {
                frac = true; i++;
                if (i < s.length() && (s.charAt(i) == '+' || s.charAt(i) == '-')) i++;
                while (i < s.length() && Character.isDigit(s.charAt(i))) i++;
            }
            String num = s.substring(start, i);
            try { return frac ? Double.parseDouble(num) : Long.parseLong(num); }
            catch (Exception e) { return Double.parseDouble(num); }
        }

        private void skipWs() { while (i < s.length() && Character.isWhitespace(s.charAt(i))) i++; }
        private boolean peek(char c) { return i < s.length() && s.charAt(i) == c; }
        private void expect(char c) { skipWs(); if (i >= s.length() || s.charAt(i) != c) throw err("esperado '" + c + "'"); i++; }
        private void consume(String lit) { if (!s.startsWith(lit, i)) throw err("esperado " + lit); i += lit.length(); }
        private RuntimeException err(String msg) { return new RuntimeException("JSON: " + msg + " pos=" + i); }
    }
}
