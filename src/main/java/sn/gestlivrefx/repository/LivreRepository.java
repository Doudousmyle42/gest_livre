package sn.gestlivrefx.repository;

import sn.gestlivrefx.ConnectionDB.Connection;
import sn.gestlivrefx.model.Livre;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivreRepository implements sn.gestlivrefx.repository.IRepository<Livre> {

    @Override
    public void insert(Livre livre) {
        String sql = "INSERT INTO livre (isbn, auteur, titre, nbPages, anneePub, type_id) " +
                "VALUES (?, ?, ?, ?, ?, (SELECT id FROM type WHERE nom = ?))";
        try (java.sql.Connection conn = Connection.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, livre.getIsbn());
            ps.setString(2, livre.getAuteur());
            ps.setString(3, livre.getTitre());
            ps.setInt(4, livre.getNbPages());
            ps.setInt(5, livre.getAnneePub());
            ps.setString(6, livre.getTypeName());
            ps.executeUpdate();
            System.out.println("Livre inséré : " + livre.getTitre());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Livre livre) {
        String sql = "UPDATE livre SET isbn=?, auteur=?, titre=?, nbPages=?, anneePub=?, " +
                "type_id=(SELECT id FROM type WHERE nom=?) WHERE id=?";
        try (java.sql.Connection conn = Connection.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, livre.getIsbn());
            ps.setString(2, livre.getAuteur());
            ps.setString(3, livre.getTitre());
            ps.setInt(4, livre.getNbPages());
            ps.setInt(5, livre.getAnneePub());
            ps.setString(6, livre.getTypeName());
            ps.setInt(7, livre.getId());
            ps.executeUpdate();
            System.out.println("Livre mis à jour : " + livre.getTitre());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM livre WHERE id=?";
        try (java.sql.Connection conn = Connection.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Livre supprimé, id=" + id);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Livre findById(int id) {
        String sql = "SELECT l.id, l.isbn, l.auteur, l.titre, l.nbPages, l.anneePub, t.nom " +
                "FROM livre l JOIN type t ON l.type_id = t.id WHERE l.id=?";
        try (java.sql.Connection conn = Connection.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Livre> findAll() {
        List<Livre> livres = new ArrayList<>();
        String sql = "SELECT l.id, l.isbn, l.auteur, l.titre, l.nbPages, l.anneePub, t.nom " +
                "FROM livre l JOIN type t ON l.type_id = t.id " +
                "ORDER BY l.auteur ASC";
        try (java.sql.Connection conn = Connection.getConnexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                livres.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return livres;
    }

    /**
     * Retourne tous les livres ayant plus de 250 pages, triés par auteur.
     */
    public List<Livre> findLivresPlusDe250Pages() {
        List<Livre> livres = new ArrayList<>();
        String sql = "SELECT l.id, l.isbn, l.auteur, l.titre, l.nbPages, l.anneePub, t.nom " +
                "FROM livre l JOIN type t ON l.type_id = t.id " +
                "WHERE l.nbPages > 250 ORDER BY l.auteur ASC";
        try (java.sql.Connection conn = Connection.getConnexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                livres.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return livres;
    }

    // Méthode utilitaire pour mapper une ligne ResultSet vers un Livre
    private Livre mapRow(ResultSet rs) throws SQLException {
        return new Livre(
                rs.getInt("id"),
                rs.getString("isbn"),
                rs.getString("auteur"),
                rs.getString("titre"),
                rs.getInt("nbPages"),
                rs.getInt("anneePub"),
                rs.getString("nom")   // nom du type
        );
    }
}