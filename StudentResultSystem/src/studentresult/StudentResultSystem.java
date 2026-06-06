package studentresult;

import java.sql.*;
import java.util.HashMap;

/**
 * Student Result System
 * Course: SE-409 - Advanced Enterprise Java
 * Student: Sanchari Karmakar
 * ID: 0272230005101003
 */
public class StudentResultSystem {

    // ─── Database Configuration ───────────────────────────────────────────────
    private static final String DB_URL  = "jdbc:mysql://localhost:3306/student_result_db";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";   // change if your MySQL has a password

    // ─── Student Data Structures ──────────────────────────────────────────────
    // Array to store student names
    private static final String[] studentNames = {
        "Sanchari Karmakar",
        "Rahim Uddin",
        "Priya Das",
        "Karim Hossain",
        "Nusrat Jahan"
    };

    // HashMap<StudentID, int[]{sub1, sub2, sub3}>
    private static final HashMap<Integer, Integer[]> studentMarks = new HashMap<>();

    // ─── Grade Logic ──────────────────────────────────────────────────────────
    /**
     * Assigns a letter grade based on total marks out of 300.
     */
    private static String calculateGrade(int total) {
        double avg = total / 3.0;
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B+";
        else if (avg >= 60) return "B";
        else if (avg >= 50) return "C";
        else if (avg >= 40) return "D";
        else                return "F";
    }

    // ─── Initialise Data ─────────────────────────────────────────────────────
    private static void initData() {
        studentMarks.put(1, new Integer[]{85, 90, 78});   // Sanchari Karmakar
        studentMarks.put(2, new Integer[]{72, 68, 75});   // Rahim Uddin
        studentMarks.put(3, new Integer[]{91, 88, 95});   // Priya Das
        studentMarks.put(4, new Integer[]{55, 60, 58});   // Karim Hossain
        studentMarks.put(5, new Integer[]{40, 45, 38});   // Nusrat Jahan
    }

    // ─── Create Table ─────────────────────────────────────────────────────────
    private static void createTable(Connection conn) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS students ("
                   + "  id          BIGINT       PRIMARY KEY,"
                   + "  name        VARCHAR(100) NOT NULL,"
                   + "  subject1    INT          NOT NULL,"
                   + "  subject2    INT          NOT NULL,"
                   + "  subject3    INT          NOT NULL,"
                   + "  total       INT          NOT NULL,"
                   + "  grade       VARCHAR(5)   NOT NULL"
                   + ")";
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        }
        System.out.println("[DB] Table 'students' ready.");
    }

    // ─── Insert Records ───────────────────────────────────────────────────────
    private static void insertStudents(Connection conn) throws SQLException {
        String sql = "INSERT INTO students (id, name, subject1, subject2, subject3, total, grade) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?) "
                   + "ON DUPLICATE KEY UPDATE "
                   + "  name=VALUES(name), subject1=VALUES(subject1), "
                   + "  subject2=VALUES(subject2), subject3=VALUES(subject3), "
                   + "  total=VALUES(total), grade=VALUES(grade)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < studentNames.length; i++) {
                int seqId    = i + 1;
                Integer[] m  = studentMarks.get(seqId);
                int total    = m[0] + m[1] + m[2];
                String grade = calculateGrade(total);

                ps.setLong  (1, seqId);
                ps.setString(2, studentNames[i]);
                ps.setInt   (3, m[0]);
                ps.setInt   (4, m[1]);
                ps.setInt   (5, m[2]);
                ps.setInt   (6, total);
                ps.setString(7, grade);
                ps.executeUpdate();

                System.out.printf("[INSERT] %-20s | Sub1:%-3d Sub2:%-3d Sub3:%-3d | Total:%-3d | Grade:%s%n",
                        studentNames[i], m[0], m[1], m[2], total, grade);
            }
        }
        System.out.println();
    }

    // ─── Display All Records ──────────────────────────────────────────────────
    private static void displayAllRecords(Connection conn) throws SQLException {
        String sql = "SELECT * FROM students ORDER BY id";

        System.out.println("╔══════╦════════════════════╦══════════╦══════════╦══════════╦═══════╦═══════╗");
        System.out.println("║  ID  ║        Name        ║ Subject1 ║ Subject2 ║ Subject3 ║ Total ║ Grade ║");
        System.out.println("╠══════╬════════════════════╬══════════╬══════════╬══════════╬═══════╬═══════╣");

        try (Statement stmt = conn.createStatement();
             ResultSet rs   = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("║ %-4d ║ %-18s ║   %-6d ║   %-6d ║   %-6d ║  %-4d ║  %-4s ║%n",
                        rs.getLong  ("id"),
                        rs.getString("name"),
                        rs.getInt   ("subject1"),
                        rs.getInt   ("subject2"),
                        rs.getInt   ("subject3"),
                        rs.getInt   ("total"),
                        rs.getString("grade"));
            }
        }

        System.out.println("╚══════╩════════════════════╩══════════╩══════════╩══════════╩═══════╩═══════╝");
    }

    // ─── Main ─────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   SE-409  Advanced Enterprise Java");
        System.out.println("   Student Result System");
        System.out.println("   Student : Sanchari Karmakar");
        System.out.println("   ID      : 0272230005101003");
        System.out.println("=========================================\n");

        initData();

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            System.out.println("[DB] Connected to MySQL successfully.\n");

            createTable(conn);
            System.out.println();
            insertStudents(conn);

            System.out.println("=== All Student Records ===\n");
            displayAllRecords(conn);

        } catch (SQLException e) {
            System.err.println("[ERROR] Database error: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\n[DONE] Program finished successfully.");
    }
}
