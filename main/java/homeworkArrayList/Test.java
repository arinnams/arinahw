package homeworkArrayList;

class Student {
    String name;

    static String school = "Школа №1";

    static final int MAX_STUDENTS = 30;

    void showInfo() {
        int id = 1;

        System.out.println("Имя студента: " + name);
        System.out.println("Школа: " + school);
        System.out.println("ID студента: " + id);
        System.out.println("Максимальное количество студентов: " + MAX_STUDENTS);
    }
}

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Alina";

        Student s2 = new Student();
    }
}
