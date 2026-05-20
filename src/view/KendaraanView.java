package view;

import controller.KendaraanController;
import model.Kendaraan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class KendaraanView extends JPanel {

    private JTable table;

    private JTextField txtPlat;
    private JComboBox<String> cbJenis;
    private JTextField txtMerk;
    private JTextField txtSearch;

    private DefaultTableModel tableModel;

    private KendaraanController controller =
            new KendaraanController();

    private int selectedId = -1;

    public KendaraanView() {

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
                        "Form Kendaraan"
                )
        );

        txtPlat = new JTextField();

        cbJenis = new JComboBox<>(
                new String[]{
                        "Truk",
                        "Pick-up",
                        "Van"
                }
        );

        txtMerk = new JTextField();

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

        formPanel.add(new JLabel("Plat Nomor"));
        formPanel.add(txtPlat);

        formPanel.add(new JLabel("Jenis"));
        formPanel.add(cbJenis);

        formPanel.add(new JLabel("Merk"));
        formPanel.add(txtMerk);

        formPanel.add(btnTambah);
        formPanel.add(btnEdit);

        formPanel.add(btnHapus);
        formPanel.add(btnCari);

        tableModel = new DefaultTableModel();

        tableModel.setColumnIdentifiers(
                new String[]{
                        "ID",
                        "Plat Nomor",
                        "Jenis",
                        "Merk"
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

        List<Kendaraan> list =
                controller.getAll();

        for(Kendaraan k : list) {

            tableModel.addRow(new Object[]{
                    k.getId(),
                    k.getPlatNomor(),
                    k.getJenis(),
                    k.getMerk()
            });
        }
    }

    private void tambahData() {

        String plat = txtPlat.getText();

        String jenis =
                cbJenis.getSelectedItem().toString();

        String merk = txtMerk.getText();

        if(plat.isEmpty() || merk.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Data wajib diisi!"
            );

            return;
        }

        controller.insert(plat, jenis, merk);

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
                txtPlat.getText(),
                cbJenis.getSelectedItem().toString(),
                txtMerk.getText()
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

        List<Kendaraan> list =
                controller.search(keyword);

        for(Kendaraan k : list) {

            tableModel.addRow(new Object[]{
                    k.getId(),
                    k.getPlatNomor(),
                    k.getJenis(),
                    k.getMerk()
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

            txtPlat.setText(
                    tableModel.getValueAt(row, 1)
                            .toString()
            );

            cbJenis.setSelectedItem(
                    tableModel.getValueAt(row, 2)
                            .toString()
            );

            txtMerk.setText(
                    tableModel.getValueAt(row, 3)
                            .toString()
            );
        }
    }

    private void clearForm() {

        txtPlat.setText("");

        txtMerk.setText("");

        cbJenis.setSelectedIndex(0);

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