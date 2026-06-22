class Patient{
    static String hospitalName="City Hospital";
    static int totalPatients=0;
    String name,ailment;
    int age;
    final int patientID;

    Patient(String name,int age,String ailment,int patientID){
        this.name=name;
        this.age=age;
        this.ailment=ailment;
        this.patientID=patientID;
        totalPatients++;
    }

    static void getTotalPatients(){
        System.out.println(totalPatients);
    }
}