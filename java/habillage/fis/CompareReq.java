package fis;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class CompareReq {

    private static final String DB1_URL = "jdbc:postgresql://localhost:5432/apafis";
    private static final String DB1_USER = "postgres";
    private static final String DB1_PASSWORD = "";

    private static final String DB2_URL = "jdbc:postgresql://esr-pg:5432/apafis";
    private static final String DB2_USER = "postgres";
    private static final String DB2_PASSWORD = "Mistr@l2";

    private static final String CSV_FILE = "C:\\TEMP\\AFIS6\\diffReq.csv";

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Entrez l'ID du projet : ");
            int projectId = scanner.nextInt(); // Lire l'ID du projet
            scanner.nextLine(); // Nettoyer le buffer
            
            List<String> queries = getQueries(projectId);
            List<Map<String, String>> differences = new ArrayList<>();

            for (String query : queries) {
                Map<String, String> db1Rows = executeQuery(DB1_URL, DB1_USER, DB1_PASSWORD, query);
                Map<String, String> db2Rows = executeQuery(DB2_URL, DB2_USER, DB2_PASSWORD, query);

                for (String key : db1Rows.keySet()) {
                    if (db2Rows.containsKey(key) && !db1Rows.get(key).equals(db2Rows.get(key))) {
                        differences.add(createDifferenceMap("DB1", "DB2", key, db1Rows.get(key), db2Rows.get(key)));
                    }
                }
            }

            writeDifferencesToCSV(differences);
            System.out.println("Comparaison terminée. Résultat enregistré dans " + CSV_FILE);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static List<String> getQueries(int projectId) {
        List<String> queries = new ArrayList<>();
        queries.add("SELECT * FROM projet_autorise WHERE id = " + projectId);
        queries.add("SELECT b.* FROM projet_autorise a, delegataire b WHERE a.id = " + projectId + " AND id_delegataire = id_del");
        queries.add("SELECT b.* FROM projet_autorise a, responsable b WHERE a.id = " + projectId + " AND id_responsable = id_resp");
        queries.add("SELECT b.* FROM projet_autorise a, responsable b WHERE a.id = " + projectId + " AND id_responsable = id_pdt");
        queries.add("SELECT b.* FROM projet_autorise a, responsable b WHERE a.id = " + projectId + " AND id_responsable = id_adj");
        queries.add("SELECT b.* FROM projet_autorise a, etablissement_utilisateur_plateforme b WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu");
        queries.add("SELECT c.* FROM projet_autorise a, etablissement_utilisateur_plateforme b, delegataire c WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu AND b.id_delegataire = c.id_delegataire");
        queries.add("SELECT c.* FROM projet_autorise a, etablissement_utilisateur_plateforme b, responsable c WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu AND b.id_responsable = c.id_responsable");
        queries.add("SELECT c.* FROM projet_autorise a, etablissement_utilisateur_plateforme b, comite_d_ethique c WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu AND b.code = c.code");
        queries.add("SELECT d.* FROM projet_autorise a, etablissement_utilisateur_plateforme b, comite_d_ethique c, resp_ce d WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu AND b.code = c.code AND c.id_pdt = d.id_resp");
        queries.add("SELECT d.* FROM projet_autorise a, etablissement_utilisateur_plateforme b, comite_d_ethique c, resp_ce d WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu AND b.code = c.code AND c.id_adj = d.id_resp");
        return queries;
    }

    private static Map<String, String> executeQuery(String url, String user, String password, String query) throws Exception {
        Map<String, String> results = new HashMap<>();
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                StringBuilder rowValue = new StringBuilder();
                for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                    rowValue.append(rs.getString(i)).append(";");
                }
                String key = rs.getString(1); // Première colonne comme clé
                results.put(key, rowValue.toString());
            }
        }
        return results;
    }

    private static Map<String, String> createDifferenceMap(String db1, String db2, String id, String value1, String value2) {
        Map<String, String> difference = new HashMap<>();
        difference.put("Database1", db1);
        difference.put("Database2", db2);
        difference.put("ID", id);
        difference.put("Value1", value1);
        difference.put("Value2", value2);
        return difference;
    }

    private static void writeDifferencesToCSV(List<Map<String, String>> differences) throws IOException {
        try (FileWriter writer = new FileWriter(CSV_FILE)) {
            writer.append("Database1;Database2;ID;Value1;Value2\n");
            for (Map<String, String> difference : differences) {
                writer.append(String.join(";", difference.values())).append("\n");
            }
        }
    }
}
