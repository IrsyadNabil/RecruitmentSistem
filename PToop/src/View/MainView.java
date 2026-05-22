package View;

import Controller.CandidateController;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * MainView — tampilan utama: tabel (kiri) + form input (kanan) dalam 1 JFrame.
 * Sesuai screenshot pada soal latihan responsi.
 */
public class MainView extends JFrame {

    // Baris yang sedang dipilih di tabel
    Integer baris;

    // Controller
    CandidateController controller;

    // ===== KOMPONEN TABEL (kiri) =====
    JTable      table;
    DefaultTableModel tableModel;
    JScrollPane scrollPane;
    String[]    namaKolom = {"ID", "Name", "Path", "Writing", "Coding", "Interview", "Score", "Status"};

    // ===== KOMPONEN FORM (kanan) =====
    JLabel      labelName      = new JLabel("Name");
    JLabel      labelPath      = new JLabel("Path");
    JLabel      labelWriting   = new JLabel("Writing");
    JLabel      labelCoding    = new JLabel("Coding");
    JLabel      labelInterview = new JLabel("Interview");

    JTextField        inputName      = new JTextField();
    JTextField        inputWriting   = new JTextField();
    JTextField        inputCoding    = new JTextField();
    JTextField        inputInterview = new JTextField();
    JComboBox<String> cbPath         = new JComboBox<>(new String[]{"Android Dev", "Web Dev"});

    // ===== TOMBOL =====
    JButton btnAdd    = new JButton("Add");
    JButton btnUpdate = new JButton("Update");
    JButton btnDelete = new JButton("Delete");
    JButton btnClear  = new JButton("Clear");

    public MainView() {
        // Setup tabel
        tableModel = new DefaultTableModel(namaKolom, 0);
        table      = new JTable(tableModel);
        scrollPane = new JScrollPane(table);

        // ===== SETUP JFRAME =====
        setTitle("PT. OOP — Sistem Rekrutmen Magang");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setSize(1050, 500);
        getContentPane().setBackground(Color.WHITE);

        // ===== TABEL (sisi kiri) =====
        scrollPane.setBounds(10, 10, 650, 440);
        table.setRowHeight(24);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        add(scrollPane);

        // ===== PANEL FORM (sisi kanan) =====
        JPanel panelForm = new JPanel(null);
        panelForm.setBounds(670, 10, 355, 440);
        panelForm.setBorder(BorderFactory.createTitledBorder("Form Kandidat"));
        panelForm.setBackground(Color.WHITE);
        add(panelForm);

        // Posisi komponen dalam panelForm
        int x = 12, w = 320;

        labelName.setBounds(x, 18, w, 18);
        inputName.setBounds(x, 38, w, 30);

        labelPath.setBounds(x, 76, w, 18);
        cbPath.setBounds(x, 96, w, 30);

        labelWriting.setBounds(x, 134, w, 18);
        inputWriting.setBounds(x, 154, w, 30);

        labelCoding.setBounds(x, 192, w, 18);
        inputCoding.setBounds(x, 212, w, 30);

        labelInterview.setBounds(x, 250, w, 18);
        inputInterview.setBounds(x, 270, w, 30);

        // 4 tombol — 2 kolom x 2 baris
        btnAdd.setBounds(x,       315, 153, 34);
        btnUpdate.setBounds(179,  315, 153, 34);
        btnDelete.setBounds(x,    355, 153, 34);
        btnClear.setBounds(179,   355, 153, 34);

        // Warna tombol
        btnAdd.setBackground(new Color(70, 130, 180));
        btnAdd.setForeground(Color.WHITE);
        btnUpdate.setBackground(new Color(60, 179, 113));
        btnUpdate.setForeground(Color.WHITE);
        btnDelete.setBackground(new Color(205, 92, 92));
        btnDelete.setForeground(Color.WHITE);
        btnClear.setBackground(new Color(169, 169, 169));
        btnClear.setForeground(Color.WHITE);

        // Tambah semua ke panelForm
        panelForm.add(labelName);      panelForm.add(inputName);
        panelForm.add(labelPath);      panelForm.add(cbPath);
        panelForm.add(labelWriting);   panelForm.add(inputWriting);
        panelForm.add(labelCoding);    panelForm.add(inputCoding);
        panelForm.add(labelInterview); panelForm.add(inputInterview);
        panelForm.add(btnAdd);
        panelForm.add(btnUpdate);
        panelForm.add(btnDelete);
        panelForm.add(btnClear);

        // ===== INISIASI CONTROLLER & LOAD DATA =====
        controller = new CandidateController(this);
        controller.showAllCandidates();

        // ===== EVENT: klik baris tabel → isi form otomatis =====
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                baris = table.getSelectedRow();
                controller.fillFormFromTable(baris);
            }
        });

        // ===== EVENT TOMBOL =====
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.addCandidate();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.updateCandidate(baris);
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.deleteCandidate(baris);
                baris = null; // reset baris setelah hapus (sama seperti referensi)
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
                baris = null;
                table.clearSelection();
            }
        });

        setVisible(true);
    }

    // ===== GETTER untuk controller (Encapsulation) =====
    public String getInputName()      { return inputName.getText().trim(); }
    public String getInputPath()      { return cbPath.getSelectedItem().toString(); }
    public String getInputWriting()   { return inputWriting.getText().trim(); }
    public String getInputCoding()    { return inputCoding.getText().trim(); }
    public String getInputInterview() { return inputInterview.getText().trim(); }
    public JTable getTableCandidate() { return table; }

    // ===== Isi form dari data tabel (dipanggil controller saat klik baris) =====
    public void setFormValues(String name, String path, String writing, String coding, String interview) {
        inputName.setText(name);
        inputWriting.setText(writing);
        inputCoding.setText(coding);
        inputInterview.setText(interview);
        cbPath.setSelectedItem(path);
    }

    // ===== Kosongkan form =====
    public void clearForm() {
        inputName.setText("");
        inputWriting.setText("");
        inputCoding.setText("");
        inputInterview.setText("");
        cbPath.setSelectedIndex(0);
    }
}
