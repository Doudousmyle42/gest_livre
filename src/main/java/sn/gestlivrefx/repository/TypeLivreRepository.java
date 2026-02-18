package sn.gestlivrefx.repository;

import sn.gestlivrefx.ConnectionDB.Connection;
import sn.gestlivrefx.model.Type;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TypeLivreRepository implements sn.gestlivrefx.repository.IRepository<Type> {

    @Override
    public void insert(Type type) {
        String sql = "INSERT INTO type (nom) VALUES (?)";
        try (java.sql.Connection conn = Connection.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, type.getnom());
            ps.executeUpdate();
            System.out.println("Type inséré : " + type.getnom());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Type type) {
        String sql = "UPDATE type SET nom=? WHERE id=?";
        try (java.sql.Connection conn = Connection.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, type.getnom());
            ps.setInt(2, type.getId());
            ps.executeUpdate();
            System.out.println("Type mis à jour : " + type.getnom());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM type WHERE id=?";
        try (java.sql.Connection conn = Connection.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Type supprimé, id=" + id);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Type findById(int id) {
        String sql = "SELECT id, nom FROM type WHERE id=?";
        try (java.sql.Connection conn = Connection.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Type(rs.getInt("id"), rs.getString("nom"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Type> findAll() {
        List<Type> types = new ArrayList<>();
        String sql = "SELECT id, nom FROM type ORDER BY nom ASC";
        try (java.sql.Connection conn = Connection.getConnexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                types.add(new Type(rs.getInt("id"), rs.getString("nom")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return types;
    }
}