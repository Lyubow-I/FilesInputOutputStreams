package student;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        StudentManagement management = new StudentManagement();

        Map<String, Integer> grades1 = Map.of("Математика", 4, "Физика", 5);
        management.addStudent("Юля", "Ф1", 1, grades1);

        Map<String, Integer> grades2 = Map.of("Математика", 3, "Физика", 2);
        management.addStudent("Миша", "Ф1", 1, grades2);

        Map<String, Integer> grades3 = Map.of("Математика", 5, "Физика", 3);
        management.addStudent("Паша", "Ф1", 1, grades2);

        management.updateCourse();
        management.removeStudentsWithAverageLessThan3();

        management.printStudents(2);
    }
}

