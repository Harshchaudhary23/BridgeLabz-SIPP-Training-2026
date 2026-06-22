class Employee{
    static String companyName="ABC Ltd";
    static int totalEmployees=0;
    String name,designation;
    final int id;

    Employee(String name,int id,String designation){
        this.name=name;
        this.id=id;
        this.designation=designation;
        totalEmployees++;
    }

    static void displayTotalEmployees(){
        System.out.println(totalEmployees);
    }
}