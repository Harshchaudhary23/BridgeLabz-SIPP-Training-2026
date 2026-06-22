class ChargingStation {

    static int totalStations = 0;
    static double electricityRate = 10.0;

    int stationId;
    double unitsConsumed;

    ChargingStation(int stationId, double unitsConsumed) {
        this.stationId = stationId;
        this.unitsConsumed = unitsConsumed;
        totalStations++;
    }

    double calculateBill() {
        return unitsConsumed * electricityRate;
    }

    void displayStationDetails() {
        System.out.println("Station ID: " + stationId);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Electricity Rate: " + electricityRate);
        System.out.println("Bill Amount: " + calculateBill());
    }

    public static void main(String[] args) {

        ChargingStation s1 = new ChargingStation(1, 75);
        ChargingStation s2 = new ChargingStation(2, 45);
        ChargingStation s3 = new ChargingStation(3, 67);

        s1.displayStationDetails();
        System.out.println();

        s2.displayStationDetails();
        System.out.println();

        System.out.println("Total Stations: " + totalStations);
    }
}