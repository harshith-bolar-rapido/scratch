package bike.rapido.patterns.creational.builder;

public class Main {
    public static void main(String[] args) {
        House house1 = House.builder()
                .setNumBathrooms(1)
                .setNumBedrooms(2)
                .setOwner("John Doe")
                .build();

        House house2 = House.builder()
                .setNumBedrooms(4)
                .setNumBathrooms(2)
                .hasSwimmingPool()
                .setOwner("Jane Smith")
                .build();

        System.out.println(house1);
        System.out.println(house2);
    }
}
