package Model;

/**
 * Candidate — class abstract sebagai parent dari AndroidDeveloper & WebDeveloper.
 *
 * Konsep OOP :
 * - Encapsulation  : semua field private, diakses lewat getter/setter
 * - Inheritance    : AndroidDeveloper & WebDeveloper extends class ini
 * - Implements     : InterfaceRecruitment (wajib punya calculateScore & getStatus)
 * - Abstract       : tidak bisa di-instantiate langsung, harus lewat child class
 */
public abstract class Candidate implements InterfaceRecruitment {

    // ===== ENCAPSULATION: semua field private =====
    private int    id;
    private String name;
    private String path;
    private double writing;
    private double coding;
    private double interview;

    // ===== CONSTRUCTOR =====
    public Candidate(String name, String path, double writing, double coding, double interview) {
        this.name      = name;
        this.path      = path;
        this.writing   = writing;
        this.coding    = coding;
        this.interview = interview;
    }

    // ===== GETTER & SETTER =====

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public double getWriting() { return writing; }
    public void setWriting(double writing) { this.writing = writing; }

    public double getCoding() { return coding; }
    public void setCoding(double coding) { this.coding = coding; }

    public double getInterview() { return interview; }
    public void setInterview(double interview) { this.interview = interview; }

    // ===== IMPLEMENTASI calculateScore() dari interface =====
    // getStatus() tidak diimplementasikan di sini → diserahkan ke child class (Polymorphism)
    @Override
    public double calculateScore() {
        return (writing + coding + interview) / 3.0;
    }
}
