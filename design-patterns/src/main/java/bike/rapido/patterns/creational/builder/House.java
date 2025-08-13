package bike.rapido.patterns.creational.builder;

public class House {
    private int numBedrooms;
    private int numBathrooms;
    private boolean hasSwimmingPool;
    private String owner;

    public House() {}

    public static class Builder {
        private int numBedrooms;
        private int numBathrooms;
        private boolean hasSwimmingPool = false;
        private String owner;

        public Builder setNumBedrooms(int numBedrooms) {
            this.numBedrooms = numBedrooms;
            return this;
        }

        public Builder setNumBathrooms(int numBathrooms) {
            this.numBathrooms = numBathrooms;
            return this;
        }

        public Builder hasSwimmingPool() {
            this.hasSwimmingPool = true;
            return this;
        }

        public Builder setOwner(String owner) {
            this.owner = owner;
            return this;
        }

        public House build() {
            House house = new House();
            house.numBedrooms = this.numBedrooms;
            house.numBathrooms = this.numBathrooms;
            house.hasSwimmingPool = this.hasSwimmingPool;
            house.owner = this.owner;
            return house;
        }
    }

    public static Builder builder() {
        return new Builder();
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
