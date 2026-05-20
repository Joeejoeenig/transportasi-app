package dao;

import config.DBConnection;
import model.Kendaraan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class KendaraanDAO {

    Connection conn = DBConnection.getConnection();

    public void insert(Kendaraan kendaraan) {

        try {

            String sql = "INSERT INTO kendaraan VALUES (null, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, kendaraan.getPlatNomor());
            ps.setString(2, kendaraan.getJenis());
            ps.setString(3, kendaraan.getMerk());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Insert gagal : " + e.getMessage());
        }
    }

    public void update(Kendaraan kendaraan) {

        try {

            String sql = "UPDATE kendaraan SET plat_nomor=?, jenis=?, merk=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, kendaraan.getPlatNomor());
            ps.setString(2, kendaraan.getJenis());
            ps.setString(3, kendaraan.getMerk());
            ps.setInt(4, kendaraan.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Update gagal : " + e.getMessage());
        }
    }

    public void delete(int id) {

        try {

            String sql = "DELETE FROM kendaraan WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Delete gagal : " + e.getMessage());
        }
    }

    public List<Kendaraan> getAll() {

        List<Kendaraan> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM kendaraan";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Kendaraan kendaraan = new Kendaraan();

                kendaraan.setId(rs.getInt("id"));
                kendaraan.setPlatNomor(rs.getString("plat_nomor"));
                kendaraan.setJenis(rs.getString("jenis"));
                kendaraan.setMerk(rs.getString("merk"));

                list.add(kendaraan);
            }

        } catch (Exception e) {
            System.out.println("Get data gagal : " + e.getMessage());
        }

        return list;
    }

    public List<Kendaraan> search(String keyword) {

        List<Kendaraan> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM kendaraan WHERE plat_nomor LIKE ? OR merk LIKE ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Kendaraan kendaraan = new Kendaraan();

                kendaraan.setId(rs.getInt("id"));
                kendaraan.setPlatNomor(rs.getString("plat_nomor"));
                kendaraan.setJenis(rs.getString("jenis"));
                kendaraan.setMerk(rs.getString("merk"));

                list.add(kendaraan);
            }

        } catch (Exception e) {
            System.out.println("Search gagal : " + e.getMessage());
        }

        return list;
    }
}