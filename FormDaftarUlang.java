import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FormDaftarUlang extends JFrame implements ActionListener {
    JLabel titleLabel;
    JLabel namaLabel, tanggalLabel, noDaftarLabel, telpLabel, alamatLabel, emailLabel, jurusanLabel;

    JTextField namaField, tanggalField, noDaftarField, telpField, alamatField, emailField;
    JTextArea alamatArea;

    JComboBox<String> jurusanBox;

    JButton submitBtn, resetBtn;

    public FormDaftarUlang() {
        setTitle("Form Pendaftaran Ulang Mahasiswa Baru");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 240, 255));

        titleLabel = new JLabel("Form Pendaftaran Ulang Mahasiswa Baru");
        titleLabel.setBounds(90, 20, 350, 30);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        panel.add(titleLabel);

        namaLabel = new JLabel("Nama Lengkap");
        namaLabel.setBounds(50, 80, 120, 25);
        panel.add(namaLabel);

        namaField = new JTextField();
        namaField.setBounds(180, 80, 220, 25);
        panel.add(namaField);

        tanggalLabel = new JLabel("Tanggal Lahir");
        tanggalLabel.setBounds(50, 120, 120, 25);
        panel.add(tanggalLabel);

        tanggalField = new JTextField();
        tanggalField.setBounds(180, 120, 220, 25);
        panel.add(tanggalField);

        noDaftarLabel = new JLabel("No. Pendaftaran");
        noDaftarLabel.setBounds(50, 160, 120, 25);
        panel.add(noDaftarLabel);

        noDaftarField = new JTextField();
        noDaftarField.setBounds(180, 160, 220, 25);
        panel.add(noDaftarField);

        telpLabel = new JLabel("No. Telepon");
        telpLabel.setBounds(50, 200, 120, 25);
        panel.add(telpLabel);

        telpField = new JTextField();
        telpField.setBounds(180, 200, 220, 25);
        panel.add(telpField);

        alamatLabel = new JLabel("Alamat");
        alamatLabel.setBounds(50, 240, 120, 25);
        panel.add(alamatLabel);

        alamatArea = new JTextArea();
        alamatArea.setLineWrap(true);
        alamatArea.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(alamatArea);
        scroll.setBounds(180, 240, 220, 60);
        panel.add(scroll);

        emailLabel = new JLabel("Email");
        emailLabel.setBounds(50, 330, 120, 25);
        panel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(180, 330, 220, 25);
        panel.add(emailField);

        jurusanLabel = new JLabel("Jurusan");
        jurusanLabel.setBounds(50, 370, 120, 25);
        panel.add(jurusanLabel);

        String jurusan[] = {"Teknik Informatika", "Sistem Informasi", "Teknik Komputer", "Teknologi Informasi", "Pendidikan Teknologi Informasi"};
        jurusanBox = new JComboBox<>(jurusan);
        jurusanBox.setBounds(180, 370, 220, 25);
        panel.add(jurusanBox);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(120, 430, 100, 35);
        submitBtn.setBackground(new Color(100, 149,  237));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.addActionListener(this);
        panel.add(submitBtn);

        resetBtn = new JButton("Reset");
        resetBtn.setBounds(260, 430, 100, 35);
        resetBtn.setBackground(new Color(100, 149, 237));
        resetBtn.setForeground(Color.WHITE);
        resetBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
        panel.add(resetBtn);
        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (namaField.getText().isEmpty() ||
            tanggalField.getText().isEmpty() ||
            noDaftarField.getText().isEmpty() ||
            telpField.getText().isEmpty() ||
            alamatArea.getText().isEmpty() ||
            emailField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        } else {
            int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin data yang Anda isi sudah benar", "Konfirmasi", JOptionPane.OK_CANCEL_OPTION);
            if (confirm == JOptionPane.OK_OPTION) {
                tampilkanData();
            }
        }
    }

    public void clearForm() {
        namaField.setText("");
        tanggalField.setText("");
        noDaftarField.setText("");
        telpField.setText("");
        alamatArea.setText("");
        emailField.setText("");
    }

    public void tampilkanData() {
        JFrame hasilFrame = new JFrame("Data Mahasiswa");
        hasilFrame.setSize(500, 550);
        hasilFrame.setLocationRelativeTo(null);
        hasilFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(230, 240, 255));

        JLabel title = new JLabel("Data Mahasiswa", JLabel.CENTER);
        title.setFont(new Font("Poppins", Font.BOLD, 18));
        title.setForeground(new Color(25, 70, 240));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        
        JPanel dataPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        dataPanel.setBackground(Color.WHITE);
        dataPanel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createTitledBorder("Informasi Mahasiswa"), 
                            BorderFactory.createEmptyBorder(20, 30, 20, 30)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.anchor = GridBagConstraints.WEST;

        String[] labels = {"Nama Lengkap:", "Tanggal Lahir:", "No. Pendaftaran:", "No. Telepon:", "Alamat:", "Email:", "Jurusan:"};
        String[] values = {namaField.getText(), tanggalField.getText(), noDaftarField.getText(), 
                            telpField.getText(), alamatArea.getText(), 
                            emailField.getText(), jurusanBox.getSelectedItem().toString()};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            dataPanel.add(new JLabel(labels[i]), gbc);
            gbc.gridx = 1;
            dataPanel.add(new JLabel(values[i]), gbc);
        }

        JButton selesaiBtn = new JButton("Selesai");
        selesaiBtn.setBackground(new Color(70, 130, 180));
        selesaiBtn.setForeground(Color.WHITE);
        selesaiBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                hasilFrame.dispose();
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(230, 240, 255));
        buttonPanel.add(selesaiBtn);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(dataPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        hasilFrame.add(mainPanel);
        hasilFrame.setVisible(true);
    }

    public static void main(String[] args) {
        new FormDaftarUlang();
    }
}