package bike.rapido.patterns.creational.builder;

public class HouseBuilder {
    int numBedrooms;
    int numBathrooms;
    boolean hasSwimmingPool = false;
    String owner;

    public HouseBuilder() {
    }

    public HouseBuilder setNumBathrooms(Integer numBathrooms) {
        this.numBathrooms = numBathrooms;
        return this;
    }

    public HouseBuilder setNumBedrooms(Integer numBedrooms) {
        this.numBedrooms = numBedrooms;
        return this;
    }

    public HouseBuilder hasSwimmingPool() {
        this.hasSwimmingPool = true;
        return this;
    }

    public HouseBuilder setOwner(String owner) {
        this.owner = owner;
        return this;
    }

    public House build() {
        return new House(this);
    }
}