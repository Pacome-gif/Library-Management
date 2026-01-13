package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Classe pour gérer la connexion à la base PostgreSQL
 * et créer automatiquement les tables si elles n'existent pas.
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/librarymanagement";
    private static final String USER = "pacome";
    private static final String PASSWORD = "pac.10";

    /**
     * Obtient une connexion à la base PostgreSQL.
     * Crée automatiquement les tables si elles n'existent pas.
     */
    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        initTables(conn);
        return conn;
    }

    /**
     * Crée les tables "livres", "membres" et "emprunts" si elles n'existent pas.
     */
    private static void initTables(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            System.out.println("Création des tables...");
            // Table livres
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS livres (
                    id SERIAL PRIMARY KEY,
                    titre VARCHAR(255) NOT NULL,
                    auteur VARCHAR(255) NOT NULL,
                    categorie VARCHAR(100),
                    nombre_exemplaires INT DEFAULT 1
                )
            """);

            // Table membres
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS membres (
                    id SERIAL PRIMARY KEY,
                    nom VARCHAR(100) NOT NULL,
                    prenom VARCHAR(100) NOT NULL,
                    email VARCHAR(150) UNIQUE,
                    date_adhesion DATE NOT NULL
                )
            """);

            // Table emprunts
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS emprunts (
                    id SERIAL PRIMARY KEY,
                    membre_id INT NOT NULL REFERENCES membres(id),
                    livre_id INT NOT NULL REFERENCES livres(id),
                    date_emprunt DATE NOT NULL,
                    date_retour_prevue DATE NOT NULL,
                    date_retour_effective DATE
                )
            """);
        }
    }

    // Pour tester rapidement la connexion et la création des tables
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            System.out.println("Connexion établie et tables créées (si elles n'existaient pas).");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
