class Student{
    static String universityName="AKTU";
    static int totalStudents=0;
    String name,grade;
    final int rollNumber;

    Student(String name,int rollNumber,String grade){
        this.name=name;
        this.rollNumber=rollNumber;
        this.grade=grade;
        totalStudents++;
    }

    static void displayTotalStudents(){
        System.out.println(totalStudents);
    }
}