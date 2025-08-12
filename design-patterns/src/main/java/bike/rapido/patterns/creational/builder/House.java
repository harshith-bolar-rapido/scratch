package bike.rapido.patterns.creational.builder;

public class House {
    private int numBedrooms;
    private int numBathrooms;
    private boolean hasSwimmingPool;
    private String owner;

    House(HouseBuilder builder) {
        this.numBedrooms = builder.numBedrooms;
        this.numBathrooms = builder.numBathrooms;
        this.hasSwimmingPool = builder.hasSwimmingPool;
        this.owner = builder.owner;
    }

    @Override
    public String toString() {
        return "House{" +
                "numBedrooms=" + numBedrooms +
                ", numBathrooms=" + numBathrooms +
                ", hasSwimmingPool=" + hasSwimmingPool +
                ", owner='" + owner + '\'' +
                '}';
    }
}
