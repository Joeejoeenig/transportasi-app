package dao;

import config.DBConnection;
import model.Sopir;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SopirDAO {

    Connection conn = DBConnection.getConnection();

    public void insert(Sopir sopir) {

        try {

            String sql = "INSERT INTO sopir VALUES (null, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, sopir.getNama());
            ps.setString(2, sopir.getNoSim());
            ps.setString(3, sopir.getNoHp());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Insert gagal : " + e.getMessage());
        }
    }

    public void update(Sopir sopir) {

        try {

            String sql = "UPDATE sopir SET nama=?, no_sim=?, no_hp=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, sopir.getNama());
            ps.setString(2, sopir.getNoSim());
            ps.setString(3, sopir.getNoHp());
            ps.setInt(4, sopir.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Update gagal : " + e.getMessage());
        }
    }

    public void delete(int id) {

        try {

            String sql = "DELETE FROM sopir WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Delete gagal : " + e.getMessage());
        }
    }

    public List<Sopir> getAll() {

        List<Sopir> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM sopir";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Sopir sopir = new Sopir();

                sopir.setId(rs.getInt("id"));
                sopir.setNama(rs.getString("nama"));
                sopir.setNoSim(rs.getString("no_sim"));
                sopir.setNoHp(rs.getString("no_hp"));

                list.add(sopir);
            }

        } catch (Exception e) {
            System.out.println("Get data gagal : " + e.getMessage());
        }

        return list;
    }

    public List<Sopir> search(String keyword) {

        List<Sopir> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM sopir WHERE nama LIKE ? OR no_sim LIKE ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Sopir sopir = new Sopir();

                sopir.setId(rs.getInt("id"));
                sopir.setNama(rs.getString("nama"));
                sopir.setNoSim(rs.getString("no_sim"));
                sopir.setNoHp(rs.getString("no_hp"));

                list.add(sopir);
            }

        } catch (Exception e) {
            System.out.println("Search gagal : " + e.getMessage());
        }

        return list;
    }
}