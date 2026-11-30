package model;

/**
 * Encapsulates student information and their exam performance.
 */
public class Student {

    private final String name;
    private int score;
    private int totalMarks;
    private int attempted;

    public Student(String name) {
        this.name       = name;
        this.score      = 0;
        this.totalMarks = 0;
        this.attempted  = 0;
    }

    // ── Getters ──────────────────────────────────────────────
    public String getName()     { return name; }
    public int    getScore()    { return score; }
    public int    getTotalMarks(){ return totalMarks; }
    public int    getAttempted(){ return attempted; }

    /** Percentage score (0–100). */
    public double getPercentage() {
        return totalMarks == 0 ? 0.0 : (score * 100.0) / totalMarks;
    }

    /** Grade based on percentage. */
    public String getGrade() {
        double p = getPercentage();
        if (p >= 90) return "A+";
        if (p >= 80) return "A";
        if (p >= 70) return "B";
        if (p >= 60) return "C";
        if (p >= 40) return "D";
        return "F";
    }

    public boolean isPassed() { return getPercentage() >= 40; }

    // ── Setters / Accumulators ────────────────────────────────
    public void addScore(int marks)      { score      += marks; }
    public void addTotalMarks(int marks) { totalMarks += marks; }
    public void incrementAttempted()     { attempted++; }
}
