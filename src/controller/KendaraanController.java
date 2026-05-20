package controller;

import dao.KendaraanDAO;
import model.Kendaraan;

import java.util.List;

public class KendaraanController {

    KendaraanDAO dao = new KendaraanDAO();

    public void insert(String plat, String jenis, String merk) {

        Kendaraan kendaraan = new Kendaraan();

        kendaraan.setPlatNomor(plat);
        kendaraan.setJenis(jenis);
        kendaraan.setMerk(merk);

        dao.insert(kendaraan);
    }

    public void update(int id, String plat, String jenis, String merk) {

        Kendaraan kendaraan = new Kendaraan();

        kendaraan.setId(id);
        kendaraan.setPlatNomor(plat);
        kendaraan.setJenis(jenis);
        kendaraan.setMerk(merk);

        dao.update(kendaraan);
    }

    public void delete(int id) {
        dao.delete(id);
    }

    public List<Kendaraan> getAll() {
        return dao.getAll();
    }

    public List<Kendaraan> search(String keyword) {
        return dao.search(keyword);
    }
}