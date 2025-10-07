package fis;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class CompareProjetAutorise {

    private static final String DB1_URL = "jdbc:postgresql://localhost:5432/apafis";
    private static final String DB1_USER = "postgres";
    private static final String DB1_PASSWORD = "";

    private static final String DB2_URL = "jdbc:postgresql://esr-pg:5432/apafis";
    private static final String DB2_USER = "postgres";
    private static final String DB2_PASSWORD = "Mistr@l2";

    private static final String OUTPUT_CSV = "C:\\TEMP\\AFIS6\\diff_projet_autorise.csv";

    public static void main(String[] args) {
        try {
            List<List<String>> differences = new ArrayList<>();
            differences.add(Arrays.asList("Database", "Table", "Column", "ID", "Value_DB1", "Value_DB2")); // En-tête CSV

            compareTableData("projet_autorise", differences);

            writeDifferencesToCSV(differences);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Compare les données de la table projet_autorise entre DB1 et DB2.
     */
    private static void compareTableData(String table, List<List<String>> differences) throws Exception {
        Map<Integer, Map<String, String>> db1Data = getTableData(DB1_URL, DB1_USER, DB1_PASSWORD, table);
        Map<Integer, Map<String, String>> db2Data = getTableData(DB2_URL, DB2_USER, DB2_PASSWORD, table);

        for (Integer id : db1Data.keySet()) {
            if (db2Data.containsKey(id)) {
                Map<String, String> row1 = db1Data.get(id);
                Map<String, String> row2 = db2Data.get(id);

                for (String column : row1.keySet()) {
                    String value1 = row1.get(column);
                    String value2 = row2.get(column);

                    if (!Objects.equals(value1, value2)) {
                        differences.add(Arrays.asList("DB1", table, column, String.valueOf(id), value1, value2));
                    }
                }
            }
        }
    }

    /**
     * Récupère les données de la table projet_autorise sous forme de Map.
     */
    private static Map<Integer, Map<String, String>> getTableData(String url, String user, String password, String table) throws Exception {
        Map<Integer, Map<String, String>> tableData = new HashMap<>();

        String query = "SELECT * FROM " + table + " WHERE id IN (51011, 51009)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                int id = rs.getInt("id");
                Map<String, String> rowValues = new HashMap<>();

                for (int i = 1; i <= columnCount; i++) {
                    String columnName = metaData.getColumnName(i);
                    String value = rs.getString(i);
                    rowValues.put(columnName, value);
                }
                tableData.put(id, rowValues);
            }
        }
        return tableData;
    }

    /**
     * Écrit les différences dans un fichier CSV.
     */
    private static void writeDifferencesToCSV(List<List<String>> differences) throws IOException {
        try (FileWriter writer = new FileWriter(OUTPUT_CSV)) {
            for (List<String> line : differences) {
                writer.append(String.join(";", line)).append("\n");
            }
        }
        System.out.println("Fichier CSV généré : " + OUTPUT_CSV);
    }
}
