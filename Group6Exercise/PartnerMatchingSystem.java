import java.util.ArrayList;
import java.util.List;

public class PartnerMatchingSystem {

    // แบบที่ 1: แสดงผลทันที (Print Directly)
    public static void generatePairsAndPrint(String[] students) {
        int n = students.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                System.out.println(students[i] + "-" + students[j]);
            }
        }
    }

    // แบบที่ 2: เก็บไว้ใน ArrayList
    public static List<String> generatePairsAndStore(String[] students) {
        int n = students.length;
        List<String> pairs = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                pairs.add(students[i] + "-" + students[j]);
            }
        }
        return pairs;
    }

    public static void main(String[] args) {
        String[] students = {"A", "B", "C", "D"};
        System.out.println("=== แสดงผลทันที ===");
        generatePairsAndPrint(students);
    }
}
