public class Student {
String name = "Kelly";
int ID = 229271;
String email = "kelly@gmail.com";

public static void main(String[] args) {

    Student std1 = new Student();

    System.out.println(std1.name);
    System.out.println(std1.ID);
    System.out.println(std1.email);
}

void getAdmin(Student std1){
    System.out.println("Non Static Method");
}

}
