package br.projeto.restsd.model;

public class CityDetails {
    private final int id;
    private final String name;
    private final String country;
    private final String countryCode;
    private final String region;
    private final String regionCode;
    private final double latitude;
    private final double longitude;
    private final long population;
    private final Integer elevationMeters;
    private final String timezone;

    public CityDetails(int id, String name, String country, String countryCode, String region, String regionCode,
                       double latitude, double longitude, long population, Integer elevationMeters, String timezone) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.countryCode = countryCode;
        this.region = region;
        this.regionCode = regionCode;
        this.latitude = latitude;
        this.longitude = longitude;
        this.population = population;
        this.elevationMeters = elevationMeters;
        this.timezone = timezone;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCountry() { return country; }
    public String getCountryCode() { return countryCode; }
    public String getRegion() { return region; }
    public String getRegionCode() { return regionCode; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public long getPopulation() { return population; }
    public Integer getElevationMeters() { return elevationMeters; }
    public String getTimezone() { return timezone; }
}
