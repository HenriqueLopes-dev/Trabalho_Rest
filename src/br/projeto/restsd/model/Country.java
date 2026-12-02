package br.projeto.restsd.model;

import java.util.List;

public class Country {
    private final String code;
    private final String name;
    private final String wikiDataId;
    private final List<String> currencyCodes;

    public Country(String code, String name, String wikiDataId, List<String> currencyCodes) {
        this.code = code;
        this.name = name;
        this.wikiDataId = wikiDataId;
        this.currencyCodes = currencyCodes;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getWikiDataId() { return wikiDataId; }
    public List<String> getCurrencyCodes() { return currencyCodes; }

    @Override
    public String toString() {
        return code + " - " + name;
    }
}
