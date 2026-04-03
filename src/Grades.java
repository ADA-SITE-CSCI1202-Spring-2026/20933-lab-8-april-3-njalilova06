import java.util.*;

public class Grades {
    public static void main(String[] args) {
        Map<String, Double> studentGpaMap = new HashMap<>();

        studentGpaMap.put("Esmer", 4.0);
        studentGpaMap.put("Nazrin", 3.74);
        studentGpaMap.put("Aysel", 3.9);
        studentGpaMap.put("Tural", 2.6);
        studentGpaMap.put("Leyla", 3.2);

        double maxGpa = Collections.max(studentGpaMap.values());
        System.out.println("Student(s) name that has the highest GPA (" + maxGpa + "):");
        for (Map.Entry<String, Double> entry : studentGpaMap.entrySet()) {
            if (entry.getValue() == maxGpa) {
                System.out.println(entry.getKey());
            }
        }

        double totalGpa = 0.0;
        for (double gpa : studentGpaMap.values()) {
            totalGpa += gpa;
        }
        double averageGpa = totalGpa / studentGpaMap.size();
        System.out.println("Average GPA: " + averageGpa);

        int countBelowAverage = 0;
        for (double gpa : studentGpaMap.values()) {
            if (gpa < averageGpa) {
                countBelowAverage++;
            }
        }
        System.out.println("Number of students below average GPA: " + countBelowAverage);
    }
}
