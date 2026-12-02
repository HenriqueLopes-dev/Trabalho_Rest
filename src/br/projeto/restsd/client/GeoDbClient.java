package br.projeto.restsd.client;

import br.projeto.restsd.model.CityDetails;
import br.projeto.restsd.model.CitySummary;
import br.projeto.restsd.model.Country;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GeoDbClient {
    private final GeoDbConfig config;
    private final HttpClient http;

    public GeoDbClient(GeoDbConfig config) {
        this.config = config;
        this.http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    }

    public List<CitySummary> findCities(String namePrefix, int limit, int offset) throws Exception {
        String path = "/geo/cities?namePrefix=" + enc(namePrefix)
                + "&limit=" + limit + "&offset=" + offset + "&sort=-population";
        Map<String, Object> root = asObject(get(path));
        List<CitySummary> out = new ArrayList<>();
        for (Object item : asArray(root.get("data"))) {
            Map<String, Object> c = asObject(item);
            out.add(new CitySummary(
                    SimpleJson.asInt(c.get("id"), 0),
                    SimpleJson.asString(c.get("name")),
                    SimpleJson.asString(c.get("country")),
                    SimpleJson.asString(c.get("countryCode")),
                    SimpleJson.asString(c.get("region")),
                    SimpleJson.asDouble(c.get("latitude"), 0),
                    SimpleJson.asDouble(c.get("longitude"), 0),
                    SimpleJson.asLong(c.get("population"), 0)
            ));
        }
        return out;
    }

    public CityDetails getCityDetails(int cityId) throws Exception {
        String path = "/geo/cities/" + cityId;
        Map<String, Object> root = asObject(get(path));
        Map<String, Object> c = asObject(root.get("data"));
        Integer elevation = c.get("elevationMeters") instanceof Number
                ? ((Number) c.get("elevationMeters")).intValue() : null;
        return new CityDetails(
                SimpleJson.asInt(c.get("id"), 0),
                SimpleJson.asString(c.get("name")),
                SimpleJson.asString(c.get("country")),
                SimpleJson.asString(c.get("countryCode")),
                SimpleJson.asString(c.get("region")),
                SimpleJson.asString(c.get("regionCode")),
                SimpleJson.asDouble(c.get("latitude"), 0),
                SimpleJson.asDouble(c.get("longitude"), 0),
                SimpleJson.asLong(c.get("population"), 0),
                elevation,
                SimpleJson.asString(c.get("timezone"))
        );
    }

    public List<Country> findCountries(String namePrefix, int limit, int offset) throws Exception {
        String path = "/geo/countries?namePrefix=" + enc(namePrefix) + "&limit=" + limit + "&offset=" + offset;
        Map<String, Object> root = asObject(get(path));
        List<Country> out = new ArrayList<>();
        for (Object item : asArray(root.get("data"))) {
            Map<String, Object> c = asObject(item);
            List<String> currencies = new ArrayList<>();
            Object cc = c.get("currencyCodes");
            if (cc instanceof List) {
                for (Object cur : (List<?>) cc) currencies.add(String.valueOf(cur));
            }
            out.add(new Country(
                    SimpleJson.asString(c.get("code")),
                    SimpleJson.asString(c.get("name")),
                    SimpleJson.asString(c.get("wikiDataId")),
                    currencies
            ));
        }
        return out;
    }

    private Object get(String path) throws Exception {
        String url = config.getBaseUrl() + path;
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(20))
                .header("X-RapidAPI-Key", config.getApiKey())
                .header("X-RapidAPI-Host", config.getHost())
                .header("Accept", "application/json")
                .GET()
                .build();
        HttpResponse<String> resp;
        try {
            resp = http.send(req, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new IOException("Falha de rede ao acessar GeoDB: " + e.getMessage(), e);
        }
        int status = resp.statusCode();
        String body = resp.body();
        if (status < 200 || status >= 300) {
            throw new ApiException(status, messageForStatus(status), body);
        }
        try {
            return SimpleJson.parse(body);
        } catch (RuntimeException e) {
            throw new IOException("Resposta JSON inválida da API: " + e.getMessage(), e);
        }
    }

    private static String messageForStatus(int status) {
        switch (status) {
            case 400: return "Requisição inválida (400). Verifique os parâmetros.";
            case 401:
            case 403: return "Não autorizado (" + status + "). Verifique a chave RapidAPI.";
            case 404: return "Recurso não encontrado (404).";
            case 429: return "Limite de requisições excedido (429). Aguarde e tente novamente.";
            default: return status >= 500 ? "Erro no servidor GeoDB (" + status + ")." : "Erro HTTP " + status;
        }
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> asObject(Object o) { return (Map<String, Object>) o; }
    @SuppressWarnings("unchecked")
    private static List<Object> asArray(Object o) { return o instanceof List ? (List<Object>) o : List.of(); }
    private static String enc(String s) { return URLEncoder.encode(s == null ? "" : s, StandardCharsets.UTF_8); }
}
