import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Collections;

public class StudentGradeSystem {

    // Store all student names
    static ArrayList<String> students = new ArrayList<>();

    // Store marks — student name → marks
    static HashMap<String, Integer> marks = new HashMap<>();

    // Store unique subjects
    static HashSet<String> subjects = new HashSet<>();

    // Track recent operations (undo feature)
    static Stack<String> recentOperations = new Stack<>();

    // Result processing queue
    static Queue<String> resultQueue = new LinkedList<>();

    // Add a student
    static void addStudent(String name, int mark) {
        students.add(name);
        marks.put(name, mark);
        recentOperations.push("Added student: " + name);
        resultQueue.add(name);
        System.out.println("✅ Added: " + name + " with marks: " + mark);
    }

    // Remove a student
    static void removeStudent(String name) {
        students.remove(name);
        marks.remove(name);
        recentOperations.push("Removed student: " + name);
        System.out.println("🗑️ Removed: " + name);
    }

    // Add subject
    static void addSubject(String subject) {
        subjects.add(subject);
        System.out.println("📚 Subject added: " + subject);
    }

    // Show leaderboard
    static void showLeaderboard() {
        System.out.println("\n🏆 LEADERBOARD:");
        System.out.println("====================");

        ArrayList<Integer> allMarks = new ArrayList<>(marks.values());
        Collections.sort(allMarks, Collections.reverseOrder());

        int rank = 1;
        for (int mark : allMarks) {
            for (String name : marks.keySet()) {
                if (marks.get(name) == mark) {
                    String grade = getGrade(mark);
                    System.out.println("Rank " + rank + ": " +
                        name + " → " + mark + " (" + grade + ")");
                    rank++;
                }
            }
        }
        System.out.println("====================");
    }

    // Get grade
    static String getGrade(int mark) {
        if (mark >= 90) return "A+";
        else if (mark >= 80) return "A";
        else if (mark >= 70) return "B";
        else if (mark >= 60) return "C";
        else return "F";
    }

    // Show topper and lowest
    static void showStats() {
        System.out.println("\n📊 STATISTICS:");
        System.out.println("Total students: " + students.size());
        System.out.println("Highest marks: " + Collections.max(marks.values()));
        System.out.println("Lowest marks: " + Collections.min(marks.values()));
        System.out.println("Subjects offered: " + subjects);
        System.out.println("Total subjects: " + subjects.size());
    }

    // Undo last operation
    static void undoLastOperation() {
        if (!recentOperations.isEmpty()) {
            System.out.println("↩️ Undid: " + recentOperations.pop());
        } else {
            System.out.println("Nothing to undo!");
        }
    }

    // Process results
    static void processResults() {
        System.out.println("\n📋 PROCESSING RESULTS:");
        while (!resultQueue.isEmpty()) {
            String student = resultQueue.poll();
            System.out.println("✅ Result processed for: " + student);
        }
        System.out.println("All results processed!");
    }

    public static void main(String[] args) {

        System.out.println("🎓 Welcome to Student Grade System!");
        System.out.println();

        // Add subjects
        addSubject("Java");
        addSubject("Python");
        addSubject("SQL");
        addSubject("Java"); // duplicate — HashSet ignores!
        addSubject("Angular");

        System.out.println();

        // Add students
        addStudent("Ritika", 95);
        addStudent("Rahul", 82);
        addStudent("Priya", 78);
        addStudent("Amit", 90);
        addStudent("Neha", 88);
        addStudent("Rohit", 65);

        System.out.println();

        // Show leaderboard
        showLeaderboard();

        // Show stats
        showStats();

        System.out.println();

        // Remove a student
        removeStudent("Rohit");

        System.out.println();

        // Undo operations
        undoLastOperation();
        undoLastOperation();

        System.out.println();

        // Process results
        processResults();

        System.out.println();

        // Final leaderboard
        showLeaderboard();
    }
}