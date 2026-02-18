package sn.gestlivrefx.repository;

import sn.gestlivrefx.model.Livre;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository NoSQL (fichier texte) pour les livres.
 * Chaque ligne = un livre sérialisé avec le séparateur |
 * Format : id|isbn|auteur|titre|nbPages|anneePub|typeName
 */
public class LivreNoSqlRepository implements sn.gestlivrefx.repository.IRepository<Livre> {

    private static final String FILE_PATH = "livres.txt";
    private static final String SEP = "\\|";
    private int nextId = 1;

    public LivreNoSqlRepository() {
        // Calculer le prochain id à partir du fichier existant
        List<Livre> existants = findAll();
        for (Livre l : existants) {
            if (l.getId() >= nextId) nextId = l.getId() + 1;
        }
    }

    @Override
    public void insert(Livre livre) {
        livre.setId(nextId++);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            bw.write(serialize(livre));
            bw.newLine();
            System.out.println("Livre inséré (NoSQL) : " + livre.getTitre());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Livre livre) {
        List<Livre> livres = findAll();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, false))) {
            for (Livre l : livres) {
                if (l.getId() == livre.getId()) {
                    bw.write(serialize(livre));
                } else {
                    bw.write(serialize(l));
                }
                bw.newLine();
            }
            System.out.println("Livre mis à jour (NoSQL) : " + livre.getTitre());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        List<Livre> livres = findAll();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, false))) {
            for (Livre l : livres) {
                if (l.getId() != id) {
                    bw.write(serialize(l));
                    bw.newLine();
                }
            }
            System.out.println("Livre supprimé (NoSQL), id=" + id);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Livre findById(int id) {
        return findAll().stream()
                .filter(l -> l.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Livre> findAll() {
        List<Livre> livres = new ArrayList<>();
        File f = new File(FILE_PATH);
        if (!f.exists()) return livres;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    livres.add(deserialize(line));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return livres;
    }

    // --- Utilitaires ---

    private String serialize(Livre l) {
        return l.getId() + "|" + l.getIsbn() + "|" + l.getAuteur() + "|" +
                l.getTitre() + "|" + l.getNbPages() + "|" + l.getAnneePub() + "|" + l.getTypeName();
    }

    private Livre deserialize(String line) {
        String[] parts = line.split(SEP, -1);
        return new Livre(
                Integer.parseInt(parts[0]),
                parts[1],
                parts[2],
                parts[3],
                Integer.parseInt(parts[4]),
                Integer.parseInt(parts[5]),
                parts[6]
        );
    }
}