import java.sql.*;
import java.util.Scanner;

// ══════════════════════════════════════════════════════════════════
//  ReclamationApp.java — Application de gestion des réclamations
//  Fonctions : Ajouter / Afficher / Supprimer
// ══════════════════════════════════════════════════════════════════

public class ReclamationApp {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     Gestion des Réclamations         ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Ajouter une réclamation");
            System.out.println("2. Afficher toutes les réclamations");
            System.out.println("3. Supprimer une réclamation");
            System.out.println("4. Quitter");
            System.out.print("Votre choix : ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addReclamation();
                case "2" -> viewReclamations();
                case "3" -> deleteReclamation();
                case "4" -> {
                    System.out.println("Au revoir!");
                    running = false;
                }
                default -> System.out.println("Choix invalide. Réessayez.");
            }
        }

        DatabaseConnection.close();
    }

    // ══════════════════════════════════════════════════════════════
    //  ADD
    // ══════════════════════════════════════════════════════════════
    static void addReclamation() {
        System.out.print("Nom du client    : ");
        String nom = scanner.nextLine().trim();

        System.out.print("Email            : ");
        String email = scanner.nextLine().trim();

        System.out.print("Objet            : ");
        String objet = scanner.nextLine().trim();

        System.out.print("Description      : ");
        String description = scanner.nextLine().trim();

        String sql = "INSERT INTO reclamations (nom, email, objet, description) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = DatabaseConnection.get().prepareStatement(sql)) {
            ps.setString(1, nom);
            ps.setString(2, email);
            ps.setString(3, objet);
            ps.setString(4, description);
            ps.executeUpdate();
            System.out.println("✔ Réclamation ajoutée avec succès!");
        } catch (SQLException e) {
            System.out.println("✘ Erreur : " + e.getMessage());
        }
    }

    // ══════════════════════════════════════════════════════════════
    //  VIEW
    // ══════════════════════════════════════════════════════════════
    static void viewReclamations() {
        String sql = "SELECT * FROM reclamations ORDER BY date_creation DESC";

        try (Statement st = DatabaseConnection.get().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n══════════════════════════════════════════════════════════════");
            System.out.printf("%-5s %-20s %-25s %-20s %-20s%n",
                "ID", "Nom", "Email", "Objet", "Date");
            System.out.println("──────────────────────────────────────────────────────────────");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-20s %-25s %-20s %-20s%n",
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("email"),
                    rs.getString("objet"),
                    rs.getTimestamp("date_creation").toString().substring(0, 16));
                System.out.println("  Description : " + rs.getString("description"));
                System.out.println("──────────────────────────────────────────────────────────────");
            }

            if (!found) System.out.println("  Aucune réclamation trouvée.");
            System.out.println("══════════════════════════════════════════════════════════════");

        } catch (SQLException e) {
            System.out.println("✘ Erreur : " + e.getMessage());
        }
    }

    // ══════════════════════════════════════════════════════════════
    //  DELETE
    // ══════════════════════════════════════════════════════════════
    static void deleteReclamation() {
        viewReclamations();
        System.out.print("ID à supprimer : ");
        String input = scanner.nextLine().trim();

        try {
            int id = Integer.parseInt(input);
            String sql = "DELETE FROM reclamations WHERE id = ?";
            try (PreparedStatement ps = DatabaseConnection.get().prepareStatement(sql)) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                if (rows > 0)
                    System.out.println("✔ Réclamation #" + id + " supprimée.");
                else
                    System.out.println("✘ Aucune réclamation avec l'ID " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("✘ ID invalide.");
        } catch (SQLException e) {
            System.out.println("✘ Erreur : " + e.getMessage());
        }
    }
}
