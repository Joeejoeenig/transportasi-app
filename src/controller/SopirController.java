package controller;

import dao.SopirDAO;
import model.Sopir;

import java.util.List;

public class SopirController {

    SopirDAO dao = new SopirDAO();

    public void insert(String nama, String noSim, String noHp) {

        Sopir sopir = new Sopir();

        sopir.setNama(nama);
        sopir.setNoSim(noSim);
        sopir.setNoHp(noHp);

        dao.insert(sopir);
    }

    public void update(int id, String nama, String noSim, String noHp) {

        Sopir sopir = new Sopir();

        sopir.setId(id);
        sopir.setNama(nama);
        sopir.setNoSim(noSim);
        sopir.setNoHp(noHp);

        dao.update(sopir);
    }

    public void delete(int id) {
        dao.delete(id);
    }

    public List<Sopir> getAll() {
        return dao.getAll();
    }

    public List<Sopir> search(String keyword) {
        return dao.search(keyword);
    }
}