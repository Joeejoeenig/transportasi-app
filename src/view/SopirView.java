package view;

import controller.SopirController;
import model.Sopir;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SopirView extends JPanel {

    private JTable table;

    private JTextField txtNama;
    private JTextField txtNoSim;
    private JTextField txtNoHp;
    private JTextField txtSearch;

    private DefaultTableModel tableModel;

    private SopirController controller =
            new SopirController();

    private int selectedId = -1;

    public SopirView() {

        setLayout(new BorderLayout());

        initComponents();

        loadTable();
    }

    private void initComponents() {

        JPanel formPanel =
                new JPanel(
                        new GridLayout(5, 2, 10, 10)
                );

        formPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Form Sopir"
                )
        );

        txtNama = new JTextField();

        txtNoSim = new JTextField();

        txtNoHp = new JTextField();

        txtSearch = new JTextField();

        JButton btnTambah =
                new JButton("Tambah");

        JButton btnEdit =
                new JButton("Edit");

        JButton btnHapus =
                new JButton("Hapus");

        JButton btnCari =
                new JButton("Cari");

        styleButton(btnTambah);
        styleButton(btnEdit);
        styleButton(btnHapus);
        styleButton(btnCari);

        formPanel.add(new JLabel("Nama Sopir"));
        formPanel.add(txtNama);

        formPanel.add(new JLabel("No SIM"));
        formPanel.add(txtNoSim);

        formPanel.add(new JLabel("No HP"));
        formPanel.add(txtNoHp);

        formPanel.add(btnTambah);
        formPanel.add(btnEdit);

        formPanel.add(btnHapus);
        formPanel.add(btnCari);

        tableModel = new DefaultTableModel();

        tableModel.setColumnIdentifiers(
                new String[]{
                        "ID",
                        "Nama Sopir",
                        "No SIM",
                        "No HP"
                }
        );

        table = new JTable(tableModel);

        table.setRowHeight(25);

        JScrollPane scrollPane =
                new JScrollPane(table);

        JPanel topPanel =
                new JPanel(new BorderLayout());

        topPanel.add(formPanel, BorderLayout.CENTER);

        JPanel searchPanel =
                new JPanel(new BorderLayout());

        searchPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Search"
                )
        );

        searchPanel.add(txtSearch, BorderLayout.CENTER);

        topPanel.add(searchPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        add(scrollPane, BorderLayout.CENTER);

        btnTambah.addActionListener(e -> tambahData());

        btnEdit.addActionListener(e -> editData());

        btnHapus.addActionListener(e -> hapusData());

        btnCari.addActionListener(e -> cariData());

        table.getSelectionModel()
                .addListSelectionListener(
                        e -> pilihData()
                );
    }

    private void loadTable() {

        tableModel.setRowCount(0);

        List<Sopir> list =
                controller.getAll();

        for(Sopir s : list) {

            tableModel.addRow(new Object[]{
                    s.getId(),
                    s.getNama(),
                    s.getNoSim(),
                    s.getNoHp()
            });
        }
    }

    private void tambahData() {

        String nama = txtNama.getText();

        String noSim = txtNoSim.getText();

        String noHp = txtNoHp.getText();

        if(nama.isEmpty()
                || noSim.isEmpty()
                || noHp.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Semua field wajib diisi!"
            );

            return;
        }

        controller.insert(nama, noSim, noHp);

        JOptionPane.showMessageDialog(
                this,
                "Data berhasil ditambahkan!"
        );

        clearForm();

        loadTable();
    }

    private void editData() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data terlebih dahulu!"
            );

            return;
        }

        controller.update(
                selectedId,
                txtNama.getText(),
                txtNoSim.getText(),
                txtNoHp.getText()
        );

        JOptionPane.showMessageDialog(
                this,
                "Data berhasil diupdate!"
        );

        clearForm();

        loadTable();
    }

    private void hapusData() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data terlebih dahulu!"
            );

            return;
        }

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Yakin ingin hapus?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION
                );

        if(confirm == JOptionPane.YES_OPTION) {

            controller.delete(selectedId);

            JOptionPane.showMessageDialog(
                    this,
                    "Data berhasil dihapus!"
            );

            clearForm();

            loadTable();
        }
    }

    private void cariData() {

        String keyword = txtSearch.getText();

        tableModel.setRowCount(0);

        List<Sopir> list =
                controller.search(keyword);

        for(Sopir s : list) {

            tableModel.addRow(new Object[]{
                    s.getId(),
                    s.getNama(),
                    s.getNoSim(),
                    s.getNoHp()
            });
        }
    }

    private void pilihData() {

        int row = table.getSelectedRow();

        if(row != -1) {

            selectedId = Integer.parseInt(
                    tableModel.getValueAt(row, 0)
                            .toString()
            );

            txtNama.setText(
                    tableModel.getValueAt(row, 1)
                            .toString()
            );

            txtNoSim.setText(
                    tableModel.getValueAt(row, 2)
                            .toString()
            );

            txtNoHp.setText(
                    tableModel.getValueAt(row, 3)
                            .toString()
            );
        }
    }

    private void clearForm() {

        txtNama.setText("");

        txtNoSim.setText("");

        txtNoHp.setText("");

        selectedId = -1;
    }

    private void styleButton(JButton button) {

        button.setBackground(
                new Color(37, 99, 235)
        );

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);
    }
}