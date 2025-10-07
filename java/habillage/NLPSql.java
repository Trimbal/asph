package habillage;


	
	import opennlp.tools.tokenize.*;
	import opennlp.tools.postag.*;
	import com.google.gson.*;
	import java.io.*;
	import java.util.*;

	public class NLPSql {

	    public static void main(String[] args) {
	        try {
	            // Charger le schéma de la base de données depuis un fichier JSON
	            String schemaFilePath = "db_schema.json"; // Chemin du fichier JSON
	            DatabaseSchema schema = loadDatabaseSchema(schemaFilePath);

	            // Phrase en langage naturel à analyser
	            String text = getInputText(args); // Lecture de la phrase (soit de la ligne de commande, soit d'un fichier)

	            // Charger les modèles de Tokenisation et de POS Tagging
	            TokenizerModel tokenModel = new TokenizerModel(new FileInputStream("en-token.bin"));
	            Tokenizer tokenizer = new TokenizerME(tokenModel);

	            POSModel posModel = new POSModel(new FileInputStream("en-pos-maxent.bin"));
	            POSTaggerME posTagger = new POSTaggerME(posModel);

	            // Tokenisation et POS Tagging
	            String[] tokens = tokenizer.tokenize(text);
	            String[] tags = posTagger.tag(tokens);

	            // Affichage du POS tagging pour le débogage
	            for (int i = 0; i < tokens.length; i++) {
	                System.out.println(tokens[i] + " --> " + tags[i]);
	            }

	            // Extraire les entités (tables, colonnes, conditions, valeurs)
	            String table = "";
	            String column = "";
	            String condition = "";
	            String value = "";

	            // Logique d'extraction d'entités
	            for (int i = 0; i < tokens.length; i++) {
	                // Identifier les tables et les colonnes en fonction du schéma
	                for (Table tbl : schema.getTables()) {
	                    if (tokens[i].toLowerCase().equals(tbl.getName().toLowerCase())) {
	                        table = tbl.getName();
	                    }
	                    for (String col : tbl.getColumns()) {
	                        if (tokens[i].toLowerCase().equals(col.toLowerCase())) {
	                            column = col;
	                        }
	                    }
	                }

	                // Identifier les conditions
	                if (tags[i].equals("JJ") && tokens[i].toLowerCase().equals("supérieur")) {
	                    condition = ">"; // Condition SQL
	                }

	                // Identifier les valeurs (nombres)
	                if (tags[i].equals("CD") && tokens[i].matches("\\d+")) {
	                    value = tokens[i]; // Valeur à comparer
	                }
	            }

	            // Générer la requête SQL
	            if (!table.isEmpty() && !column.isEmpty() && !condition.isEmpty() && !value.isEmpty()) {
	                String sqlQuery = generateSQLQuery(table, column, condition, value);
	                System.out.println("Requête SQL générée: " + sqlQuery);
	            } else {
	                System.out.println("Impossible de générer une requête à partir de la phrase donnée.");
	            }

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    // Fonction pour générer la requête SQL
	    private static String generateSQLQuery(String table, String column, String condition, String value) {
	        return "SELECT * FROM " + table + " WHERE " + column + " " + condition + " " + value + ";";
	    }

	    // Fonction pour lire le schéma de la base de données depuis un fichier JSON
	    private static DatabaseSchema loadDatabaseSchema(String filePath) throws IOException {
	        Gson gson = new Gson();
	        FileReader reader = new FileReader(filePath);
	        return gson.fromJson(reader, DatabaseSchema.class);
	    }

	    // Fonction pour récupérer le texte à analyser (soit depuis la ligne de commande, soit depuis un fichier)
	    private static String getInputText(String[] args) throws IOException {
	        if (args.length > 0) {
	            // Si la phrase est passée en argument
	            return String.join(" ", args);
	        } else {
	            // Sinon, lire depuis un fichier
	            BufferedReader br = new BufferedReader(new FileReader("input_phrase.txt"));
	            return br.readLine();
	        }
	    }
	}

	// Classe représentant le schéma de la base de données (tables et colonnes)
	class DatabaseSchema {
	    private List<Table> tables;

	    public List<Table> getTables() {
	        return tables;
	    }

	    public void setTables(List<Table> tables) {
	        this.tables = tables;
	    }
	}

	// Classe représentant une table de la base de données
	class Table {
	    private String name;
	    private List<String> columns;

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public List<String> getColumns() {
	        return columns;
	    }

	    public void setColumns(List<String> columns) {
	        this.columns = columns;
	    }
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
