package student;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class StudentManagement {
    private List<Student> students;

    public StudentManagement() {
        this.students = new ArrayList<>();
    }

    public void addStudent(String name, String group, int course, Map<String, Integer> grades) {
        students.add(new Student(name, group, course, grades));
    }

    public void removeStudentsWithAverageLessThan3() {
        students.removeIf(student -> student.getAverageGrade() < 3);
    }

    public void updateCourse() {
        students.forEach(student -> {
            if (student.getAverageGrade() >= 3) {
                student.increaseCourse();
            }
        });
    }

    public void printStudents(int course) {
        System.out.println("Студенты на курсе " + course);
        students.stream()
                .filter(student -> student.course == course)
                .forEach(student -> System.out.println(student.name));
    }
}

