package fis;


import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CompareBdd {

    private static final String DB1_URL = "jdbc:postgresql://localhost:5432/apafis";
    private static final String DB1_USER = "postgres";
    private static final String DB1_PASSWORD = "";

    private static final String DB2_URL = "jdbc:postgresql://esr-pg:5432/apafis";
    private static final String DB2_USER = "postgres";
    private static final String DB2_PASSWORD = "Mistr@l2";

    public static void main(String[] args) {
        try {
            List<String> tablesToCompare = getTablesToCompare();

            List<Map<String, String>> differences = new ArrayList<>();

            for (String table : tablesToCompare) {
                Map<String, String> db1Rows = getRowsFromTable(DB1_URL, DB1_USER, DB1_PASSWORD, table);
                Map<String, String> db2Rows = getRowsFromTable(DB2_URL, DB2_USER, DB2_PASSWORD, table);

                for (String key : db1Rows.keySet()) {
                    if (db2Rows.containsKey(key) && !db1Rows.get(key).equals(db2Rows.get(key))) {
                        differences.add(createDifferenceMap("yourdb_v9", table, key, db1Rows.get(key), db2Rows.get(key)));
                    }
                }
            }

            writeDifferencesToCSV(differences);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static List<String> getTablesToCompare() throws Exception {
        List<String> tables = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB1_URL, DB1_USER, DB1_PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT table_name FROM information_schema.columns WHERE column_name IN ('id_proj')")) {

            while (rs.next()) {
                tables.add(rs.getString("table_name"));
            }
        }
        return tables;
    }

    private static Map<String, String> getRowsFromTable(String url, String user, String password, String table) throws Exception {
        Map<String, String> rows = new HashMap<>();
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM " + table + " WHERE id_proj IN (51011, 51009)")) {

            while (rs.next()) {
                StringBuilder rowValue = new StringBuilder();
                for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                    rowValue.append(rs.getString(i)).append(";");
                }
                rows.put(rs.getString("id_proj"), rowValue.toString());
            }
        }
        return rows;
    }

    private static Map<String, String> createDifferenceMap(String dbName, String tableName, String id, String value1, String value2) {
        Map<String, String> difference = new HashMap<>();
        difference.put("Database", dbName);
        difference.put("Table", tableName);
        difference.put("IDPROJ", id);
        difference.put("Value1", value1);
        difference.put("Value2", value2);
        return difference;
    }

    private static void writeDifferencesToCSV(List<Map<String, String>> differences) throws IOException {
        try (FileWriter writer = new FileWriter("C:\\TEMP\\AFIS6\\diffV4V6.csv")) {
            writer.append("Database,Table,ID,Value1,Value2\n");
            for (Map<String, String> difference : differences) {
                writer.append(String.join(";", difference.values())).append("\n");
            }
        }
    }
}



