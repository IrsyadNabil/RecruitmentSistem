package Model;

/**
 * WebDeveloper — child class dari Candidate untuk jalur Web Developer.
 *
 * Konsep OOP :
 * - Inheritance   : extends Candidate
 * - Polymorphism  : override getStatus() dengan implementasi sendiri
 */
public class WebDeveloper extends Candidate {

    public WebDeveloper(String name, double writing, double coding, double interview) {
        // Memanggil constructor parent dengan path "Web Dev"
        super(name, "Web Dev", writing, coding, interview);
    }

    /**
     * Polymorphism: getStatus() di-override.
     * Batas minimum nilai untuk Web Developer adalah 85.
     */
    @Override
    public String getStatus() {
        return calculateScore() >= 85 ? "DITERIMA" : "TIDAK DITERIMA";
    }
}
