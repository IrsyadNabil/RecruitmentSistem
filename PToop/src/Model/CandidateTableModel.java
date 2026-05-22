package Model;

import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 * CandidateTableModel — mengubah List<Candidate> menjadi model untuk JTable.
 */
public class CandidateTableModel extends AbstractTableModel {

    private List<Candidate> daftarCandidate;

    // Kolom tabel sesuai soal
    private String[] kolom = {"ID", "Name", "Path", "Writing", "Coding", "Interview", "Score", "Status"};

    public CandidateTableModel(List<Candidate> daftarCandidate) {
        this.daftarCandidate = daftarCandidate;
    }

    @Override
    public int getRowCount() {
        return daftarCandidate.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int col) {
        return kolom[col];
    }

    @Override
    public Object getValueAt(int row, int col) {
        Candidate c = daftarCandidate.get(row);
        switch (col) {
            case 0: return c.getId();
            case 1: return c.getName();
            case 2: return c.getPath();
            case 3: return c.getWriting();
            case 4: return c.getCoding();
            case 5: return c.getInterview();
            case 6: return String.format("%.2f", c.calculateScore());
            case 7: return c.getStatus();
            default: return null;
        }
    }

    // Mencegah sel tabel bisa diedit langsung
    @Override
    public boolean isCellEditable(int row, int col) {
        return false;
    }
}
