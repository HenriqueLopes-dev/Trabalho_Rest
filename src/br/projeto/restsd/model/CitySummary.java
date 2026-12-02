package br.projeto.restsd.model;

public class CitySummary {
    private final int id;
    private final String name;
    private final String country;
    private final String countryCode;
    private final String region;
    private final double latitude;
    private final double longitude;
    private final long population;

    public CitySummary(int id, String name, String country, String countryCode, String region,
                       double latitude, double longitude, long population) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.countryCode = countryCode;
        this.region = region;
        this.latitude = latitude;
        this.longitude = longitude;
        this.population = population;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCountry() { return country; }
    public String getCountryCode() { return countryCode; }
    public String getRegion() { return region; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public long getPopulation() { return population; }

    @Override
    public String toString() {
        return name + " - " + region + " (" + countryCode + ")";
    }
}
