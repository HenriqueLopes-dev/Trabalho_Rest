package br.projeto.restsd.client;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class GeoDbConfig {
    private final String apiKey;
    private final String host;
    private final String baseUrl;

    public GeoDbConfig(String apiKey, String host, String baseUrl) {
        this.apiKey = apiKey;
        this.host = host;
        this.baseUrl = baseUrl;
    }

    public String getApiKey() { return apiKey; }
    public String getHost() { return host; }
    public String getBaseUrl() { return baseUrl; }

    public static GeoDbConfig load() throws IOException {
        Properties props = new Properties();
        Path local = Path.of("config.properties");
        if (Files.exists(local)) {
            try (InputStream in = new FileInputStream(local.toFile());
                 java.io.InputStreamReader reader = new java.io.InputStreamReader(in, java.nio.charset.StandardCharsets.UTF_8)) {
                props.load(reader);
            }
        }
        String key = firstNonBlank(System.getenv("RAPIDAPI_KEY"), getProp(props, "rapidapi.key"));
        String host = firstNonBlank(getProp(props, "rapidapi.host"), "wft-geo-db.p.rapidapi.com");
        String baseUrl = firstNonBlank(getProp(props, "rapidapi.baseUrl"), "https://wft-geo-db.p.rapidapi.com/v1");
        if (key == null || key.isBlank() || key.contains("SUA_CHAVE")) {
            throw new IOException("Chave RapidAPI não configurada. Defina RAPIDAPI_KEY ou config.properties.");
        }
        return new GeoDbConfig(key.trim(), host.trim(), baseUrl.trim());
    }

    private static String getProp(Properties props, String name) {
        String v = props.getProperty(name);
        if (v != null) return v;
        v = props.getProperty('\uFEFF' + name);
        if (v != null) return v;
        for (String k : props.stringPropertyNames()) {
            if (k != null && k.trim().replace("\uFEFF", "").equals(name)) return props.getProperty(k);
        }
        return null;
    }

    private static String firstNonBlank(String... values) {
        for (String v : values) {
            if (v != null && !v.trim().isEmpty()) return v.trim();
        }
        return null;
    }
}
