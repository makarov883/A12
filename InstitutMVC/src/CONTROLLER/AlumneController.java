package controller;

import db.ConnexioDB;
import java.sql.*;
import java.util.ArrayList;
import model.Alumne;

public class AlumneController {

    public ArrayList<Alumne> getAlumnes() {

        ArrayList<Alumne> llista = new ArrayList<>();

        String sql = "SELECT * FROM alumnes";

        try (Connection conn = ConnexioDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Alumne a = new Alumne();
                a.setId(rs.getInt("id"));
                a.setNom(rs.getString("nom"));
                llista.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return llista;
    }
}
