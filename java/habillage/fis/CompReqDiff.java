package fis;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class CompReqDiff {

    private static final String DB1_URL = "jdbc:postgresql://localhost:5432/apafis";
    private static final String DB1_USER = "postgres";
    private static final String DB1_PASSWORD = "";

    private static final String DB2_URL = "jdbc:postgresql://esr-pg:5432/apafis";
    private static final String DB2_USER = "postgres";
    private static final String DB2_PASSWORD = "Mistr@l2";

    private static final String CSV_FILE = "C:\\TEMP\\AFIS6\\diffReqDiff.csv";

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Entrez l'ID du projet : ");
            int projectId = scanner.nextInt(); 
            scanner.nextLine(); 

            List<String> queries = getQueries(projectId);
            List<List<String>> differences = new ArrayList<>();

            for (int i = 0; i < queries.size(); i++) {
                String query = queries.get(i);
                Map<String, Map<String, String>> db1Rows = executeQuery(DB1_URL, DB1_USER, DB1_PASSWORD, query);
                Map<String, Map<String, String>> db2Rows = executeQuery(DB2_URL, DB2_USER, DB2_PASSWORD, query);

                compareResults(i + 1, db1Rows, db2Rows, differences);
            }

            writeDifferencesToCSV(differences);
            System.out.println("Comparaison terminée. Résultat enregistré dans " + CSV_FILE);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static List<String> getQueries(int projectId) {
        return Arrays.asList(
            "SELECT * FROM projet_autorise WHERE id = " + projectId,
            "SELECT b.* FROM projet_autorise a, delegataire b WHERE a.id = " + projectId + " AND id_delegataire = id_del",
            "SELECT b.* FROM projet_autorise a, responsable b WHERE a.id = " + projectId + " AND id_responsable = id_resp",
            "SELECT b.* FROM projet_autorise a, responsable b WHERE a.id = " + projectId + " AND id_responsable = id_pdt",
            "SELECT b.* FROM projet_autorise a, responsable b WHERE a.id = " + projectId + " AND id_responsable = id_adj",
            "SELECT b.* FROM projet_autorise a, etablissement_utilisateur_plateforme b WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu",
            "SELECT c.* FROM projet_autorise a, etablissement_utilisateur_plateforme b, delegataire c WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu AND b.id_delegataire = c.id_delegataire",
            "SELECT c.* FROM projet_autorise a, etablissement_utilisateur_plateforme b, responsable c WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu AND b.id_responsable = c.id_responsable",
            "SELECT c.* FROM projet_autorise a, etablissement_utilisateur_plateforme b, comite_d_ethique c WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu AND b.code = c.code",
            "SELECT d.* FROM projet_autorise a, etablissement_utilisateur_plateforme b, comite_d_ethique c, resp_ce d WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu AND b.code = c.code AND c.id_pdt = d.id_resp",
            "SELECT d.* FROM projet_autorise a, etablissement_utilisateur_plateforme b, comite_d_ethique c, resp_ce d WHERE a.id = " + projectId + " AND a.numero_eu = b.numero_eu AND b.code = c.code AND c.id_adj = d.id_resp"
        );
    }

    private static Map<String, Map<String, String>> executeQuery(String url, String user, String password, String query) throws Exception {
        Map<String, Map<String, String>> results = new HashMap<>();
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String key = rs.getString(1);
                Map<String, String> row = new HashMap<>();
                for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                    row.put(rs.getMetaData().getColumnName(i), rs.getString(i));
                }
                results.put(key, row);
            }
        }
        return results;
    }

    private static void compareResults(int queryNumber, Map<String, Map<String, String>> db1Rows, 
                                       Map<String, Map<String, String>> db2Rows, List<List<String>> differences) {
        for (String key : db1Rows.keySet()) {
            if (db2Rows.containsKey(key)) {
                Map<String, String> rowDB1 = db1Rows.get(key);
                Map<String, String> rowDB2 = db2Rows.get(key);

                for (String column : rowDB1.keySet()) {
                    String valueDB1 = rowDB1.get(column);
                    String valueDB2 = rowDB2.get(column);

                    if (!Objects.equals(valueDB1, valueDB2)) {
                        differences.add(Arrays.asList(
                            String.valueOf(queryNumber), column, valueDB1, valueDB2
                        ));
                    }
                }
            }
        }
    }

    private static void writeDifferencesToCSV(List<List<String>> differences) throws IOException {
        try (FileWriter writer = new FileWriter(CSV_FILE)) {
            writer.append("N° de la requête;Nom de colonne;Valeur DB1;Valeur DB2\n");
            for (List<String> difference : differences) {
                writer.append(String.join(";", difference)).append("\n");
            }
        }
    }
}
