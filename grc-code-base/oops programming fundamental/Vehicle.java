class Vehicle{
    static double registrationFee=1000;
    String ownerName,vehicleType;
    final String registrationNumber;

    Vehicle(String ownerName,String vehicleType,String registrationNumber){
        this.ownerName=ownerName;
        this.vehicleType=vehicleType;
        this.registrationNumber=registrationNumber;
    }

    static void updateRegistrationFee(double fee){
        registrationFee=fee;
    }
}