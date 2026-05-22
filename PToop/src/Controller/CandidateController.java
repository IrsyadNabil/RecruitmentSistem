package Controller;

import Dao.CandidateDAO;
import Model.AndroidDeveloper;
import Model.Candidate;
import Model.CandidateTableModel;
import Model.WebDeveloper;
import View.MainView;
import java.util.List;
import javax.swing.JOptionPane;

public class CandidateController {

    private MainView mainView;
    private CandidateDAO dao;

    public CandidateController(MainView mainView) {
        this.mainView = mainView;
        this.dao      = new CandidateDAO();
    }
    
    public void showAllCandidates() {
        try {
            List<Candidate> daftarCandidate = dao.getAllCandidates();
            CandidateTableModel tableModel  = new CandidateTableModel(daftarCandidate);
            mainView.getTableCandidate().setModel(tableModel);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal memuat data: " + e.getMessage());
        }
    }

    public void addCandidate() {
        try {
            // Ambil input dari form
            String name         = mainView.getInputName();
            String path         = mainView.getInputPath();
            String writingStr   = mainView.getInputWriting();
            String codingStr    = mainView.getInputCoding();
            String interviewStr = mainView.getInputInterview();

            if (name.isEmpty() || writingStr.isEmpty() || codingStr.isEmpty() || interviewStr.isEmpty()) {
                throw new Exception("Semua field harus diisi!");
            }

            double writing   = Double.parseDouble(writingStr);
            double coding    = Double.parseDouble(codingStr);
            double interview = Double.parseDouble(interviewStr);

            validateScores(writing, coding, interview);

            Candidate c;
            if ("Android Dev".equals(path)) {
                c = new AndroidDeveloper(name, writing, coding, interview);
            } else {
                c = new WebDeveloper(name, writing, coding, interview);
            }

            dao.addCandidate(c);

            JOptionPane.showMessageDialog(null,
                    "Kandidat berhasil ditambahkan!\n"
                    + "Score  : " + String.format("%.2f", c.calculateScore()) + "\n"
                    + "Status : " + c.getStatus());

            showAllCandidates(); 
            mainView.clearForm();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Nilai harus berupa angka!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void updateCandidate(Integer baris) {
        try {
            if (baris == null) {
                throw new Exception("Pilih data yang ingin diubah terlebih dahulu!");
            }

            int id = (int) mainView.getTableCandidate().getValueAt(baris, 0);

            String name         = mainView.getInputName();
            String path         = mainView.getInputPath();
            String writingStr   = mainView.getInputWriting();
            String codingStr    = mainView.getInputCoding();
            String interviewStr = mainView.getInputInterview();

            if (name.isEmpty() || writingStr.isEmpty() || codingStr.isEmpty() || interviewStr.isEmpty()) {
                throw new Exception("Semua field harus diisi!");
            }

            double writing   = Double.parseDouble(writingStr);
            double coding    = Double.parseDouble(codingStr);
            double interview = Double.parseDouble(interviewStr);

            validateScores(writing, coding, interview);

            Candidate c;
            if ("Android Dev".equals(path)) {
                c = new AndroidDeveloper(name, writing, coding, interview);
            } else {
                c = new WebDeveloper(name, writing, coding, interview);
            }
            c.setId(id);

            dao.updateCandidate(c);

            JOptionPane.showMessageDialog(null,
                    "Data berhasil diperbarui!\n"
                    + "Score  : " + String.format("%.2f", c.calculateScore()) + "\n"
                    + "Status : " + c.getStatus());

            showAllCandidates();
            mainView.clearForm();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Nilai harus berupa angka!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void deleteCandidate(Integer baris) {
        try {
            if (baris == null) {
                throw new Exception("Pilih data yang ingin dihapus terlebih dahulu!");
            }

            int    id   = (int) mainView.getTableCandidate().getValueAt(baris, 0);
            String nama = mainView.getTableCandidate().getValueAt(baris, 1).toString();

            int konfirmasi = JOptionPane.showConfirmDialog(
                    null,
                    "Hapus kandidat: " + nama + "?",
                    "Konfirmasi Hapus",
                    JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {
                dao.deleteCandidate(id);
                JOptionPane.showMessageDialog(null, "Data berhasil dihapus.");
                showAllCandidates();
                mainView.clearForm();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void fillFormFromTable(Integer baris) {
        if (baris == null) return;

        String name      = mainView.getTableCandidate().getValueAt(baris, 1).toString();
        String path      = mainView.getTableCandidate().getValueAt(baris, 2).toString();
        String writing   = mainView.getTableCandidate().getValueAt(baris, 3).toString();
        String coding    = mainView.getTableCandidate().getValueAt(baris, 4).toString();
        String interview = mainView.getTableCandidate().getValueAt(baris, 5).toString();

        mainView.setFormValues(name, path, writing, coding, interview);
    }

    private void validateScores(double writing, double coding, double interview) throws Exception {
        if (writing   < 0 || writing   > 100) throw new Exception("Nilai Writing harus antara 0 – 100!");
        if (coding    < 0 || coding    > 100) throw new Exception("Nilai Coding harus antara 0 – 100!");
        if (interview < 0 || interview > 100) throw new Exception("Nilai Interview harus antara 0 – 100!");
    }
}
