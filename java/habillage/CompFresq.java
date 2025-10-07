package habillage;

import java.io.*;
import java.nio.file.*;
import java.sql.*;
import java.text.Normalizer;
import java.util.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import com.opencsv.CSVWriter;


public class CompFresq {

    // Structure de données pour stocker une ligne
    static class Donnee {
        String nom;
        String etab;
        String tel;
        String mel;
        String nomp;
        String prenom;
        String melh;

        Donnee(String nom, String tel, String etab,String mel,String prenom,String nomp,String melh) {
            this.nom = nom;
            this.etab = etab;
            this.tel = nettoyerTel(tel);
            this.mel=mel;
            this.prenom=prenom;
            this.nomp=nomp;
            this.melh=melh;
        }
    }

    // Structure pour le résultat de la comparaison
    static class ResultatComparaison {
        String cleUAI;
        String libUAI;
        String champ;
        String valeurSQL;
        String valeurExcel;
        String resultat;

        ResultatComparaison(String cleUAI, String libUAI,String champ, String valeurSQL, String valeurExcel, String resultat) {
            this.cleUAI = cleUAI;
            this.libUAI= libUAI;
            this.champ = champ;
            this.valeurSQL = valeurSQL;
            this.valeurExcel = valeurExcel;
            this.resultat = resultat;
        }
    }

    // Méthode pour nettoyer les numéros de téléphone
    static String nettoyerTel(String tel) {
        return tel != null ? tel.replaceAll("[^0-9]", "") : "";
    }

    // Méthode pour lire un fichier CSV sans tenir compte de l'encodage
    static Map<String, Donnee> lireDepuisCSV(String path) throws IOException {
        Map<String, Donnee> map = new HashMap<>();
        
        // Utilisation de BufferedInputStream pour une lecture plus rapide des bytes
        try (BufferedInputStream bis = new BufferedInputStream(Files.newInputStream(Paths.get(path)))) {
            ByteArrayOutputStream lineBuffer = new ByteArrayOutputStream();
            int byteData;
            boolean inQuotes = false;

            while ((byteData = bis.read()) != -1) {
                // Si c'est un caractère de nouvelle ligne (caractère CR ou LF)
                if (byteData == '\n' || byteData == '\r') {
                    // Processus d'une ligne lue, si le buffer n'est pas vide
                    String line = lineBuffer.toString();
                    if (!line.trim().isEmpty()) {
                        // Ignore l'entête si nécessaire (lignes contenant UAI)
                        if (line.startsWith("UAI")) {
                            lineBuffer.reset(); // Réinitialisation pour la prochaine ligne
                            continue;
                        }

                        // Découpe la ligne en champs en utilisant le séparateur ";"
                        String[] fields = line.split(";");
                        
                        if (fields.length >= 4) {
                            String cleUAI = fields[0].trim();
                            String nom = fields[1].trim();
                            String nomutf = new String(nom.getBytes("ISO-8859-1"), "UTF-8");

                            String etab = fields[8].trim();
                            String tel = fields[12].trim();
                            String mel=fields[14].trim();
                            String prenom=fields[11].trim();
                            String nomp=fields[10].trim();
                            String melh=fields[16].trim();
                            
                            // Ajoute dans la Map
                            map.put(cleUAI, new Donnee(nomutf, tel,etab,mel,prenom,nomp,melh));
                        }
                    }
                    // Réinitialise le tampon pour la prochaine ligne
                    lineBuffer.reset();
                } else {
                    // On ajoute chaque byte (caractère) dans le tampon jusqu'à la fin de la ligne
                    lineBuffer.write(byteData);
                }
            }
        }
        return map;
    }

    // Méthode pour lire les données depuis la base de données
    static Map<String, Donnee> lireDepuisBDD(String url, String user, String password) throws SQLException {
        Map<String, Donnee> map = new HashMap<>();

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {

            String query = "SELECT e.eta_id, e.eta_uai, e.eta_name, e.eta_nomCourant, e.eta_sigle, e.eta_numero_telephone,"
            		+ " e.eta_site_web, " +
                   	"p.pers_email,p.pers_prenom,p.pers_nom,ph.pers_email mail_hand "+
            		"FROM t_etablissement e " +
                    "inner join l_etablissement_groupe eg on e.eta_id = eg.eta_id " +
                    "inner join t_groupe g on eg.grp_id = g.grp_id " +
                    "left join t_personne p on p.eta_id = e.eta_id and p.cat_fonction_id in (419, 420) " +
                    " left join t_personne ph on ph.eta_id=e.eta_id and ph.cat_fonction_id = 493 " +  

                    "WHERE g.grp_id = 55;";

            try (ResultSet rs = stmt.executeQuery(query)) {
                while (rs.next()) {
                    String cleUAI = rs.getString("eta_uai");
                    String nom = rs.getString("eta_name");
                    String nomutf = new String(nom.getBytes("ISO-8859-1"), "UTF-8");

                    String tel = rs.getString("eta_numero_telephone");  //eta_numero_telephone
                    String etab = rs.getString("eta_site_web");
                    String mel=rs.getString("pers_email");
                    String prenom=rs.getString("p.pers_prenom");
                    String nomp=rs.getString("p.pers_nom");
                    String melh=rs.getString("mail_hand");

                    map.put(cleUAI, new Donnee(nomutf, tel,etab,mel,prenom,nomp,melh));
                }
            }
            catch (Exception e)
            {
            	System.out.println("Erreur lecture boucle SQL");
            }
        }

        return map;
    }

    // Comparer les données provenant de la BDD et du CSV
    static List<ResultatComparaison> comparerDonnees(Map<String, Donnee> sql, Map<String, Donnee> excel) {
        List<ResultatComparaison> resultats = new ArrayList<>();

        for (String cle : sql.keySet()) {
            Donnee donneeSQL = sql.get(cle);
            Donnee donneeExcel = excel.get(cle);

            if (donneeExcel == null) continue;
            
            String chaine1=donneeSQL.nom;
            String chaine2=donneeExcel.nom;
            // Le mardi 9 Septembre 2025. Retour àl'état ante ( école navale/cole navale) 
            //chaine2=chaine2.replace('?', 'é'); 
            //chaine2 = Normalizer.normalize(chaine2, Normalizer.Form.NFC);
            //String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
            // Supprime les caractères diacritiques (accents)
            //chaine2= chaine2.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
            //chaine2=chaine2.replace('É', 'e');
            // neutraliser les caractères spéciaux
            
            String n1 = EncodageNeutraliseur.neutraliser(chaine1);
            String n2 = EncodageNeutraliseur.neutraliser(chaine2);

            //System.out.println("Neutralisé 1 : " + n1);
            //System.out.println("Neutralisé 2 : " + n2);

            

            // Comparaison Nom
            resultats.add(comparerChamp(cle, n2,"Nom Etab", n1, n2));
            
            // Comparaison Tel
            // enlever les espaces 
            String tel1=donneeSQL.tel.replaceAll("\\s+", "");
            String tel2=donneeExcel.tel.replaceAll("\\s+", "");
            tel1=tel1.replaceFirst("^0+", "");
            tel2=tel2.replaceFirst("^0+", "");
        
        
            
            resultats.add(comparerChamp(cle, n2,"Tel", tel1, tel2));
            
            // Comparaison Etab
            resultats.add(comparerChamp(cle, n2,"Url", donneeSQL.etab, donneeExcel.etab));

           //mel 
            resultats.add(comparerChamp(cle, n2,"Mel", donneeSQL.mel, donneeExcel.mel));
            
          //prenom 
            resultats.add(comparerChamp(cle, n2,"Prénom Resp", donneeSQL.prenom, donneeExcel.prenom));
            
          //nomp 
            resultats.add(comparerChamp(cle, n2,"Nom Resp ", donneeSQL.nomp, donneeExcel.nomp));
            
            
          //mail handicap
            resultats.add(comparerChamp(cle, n2,"Mel hand", donneeSQL.melh, donneeExcel.melh));
        }

        return resultats;
    }

    // Comparaison d’un champ
    static ResultatComparaison comparerChamp(String cle, String libcle,String champ, String valeurSQL, String valeurExcel) {
        String valSQL = valeurSQL != null ? valeurSQL.trim() : "";
        String valExcel = valeurExcel != null ? valeurExcel.trim() : "";

        String res;
        if (champ.equalsIgnoreCase("Tel")) {
            res = nettoyerTel(valSQL).equals(nettoyerTel(valExcel)) ? "OK" : "KO";
        } else {
            res = valSQL.equalsIgnoreCase(valExcel) ? "OK" : "KO";
        }

        return new ResultatComparaison(cle, libcle, champ, valSQL, valExcel, res);
    }

    // Ecriture du résultat dans un fichier Excel
    /* échec bibliothèques 
    static void ecrireResultat(List<ResultatComparaison> resultats, String path) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Comparaison");

        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Clé-UAI");
        header.createCell(1).setCellValue("Champ");
        header.createCell(2).setCellValue("Valeur SQL");
        header.createCell(3).setCellValue("Valeur Excel");
        header.createCell(4).setCellValue("Résultat");

        int rowNum = 1;
        for (ResultatComparaison r : resultats) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(r.cleUAI);
            row.createCell(1).setCellValue(r.champ);
            row.createCell(2).setCellValue(r.valeurSQL);
            row.createCell(3).setCellValue(r.valeurExcel);
            row.createCell(4).setCellValue(r.resultat);
        }

        try (FileOutputStream fos = new FileOutputStream(path)) {
            workbook.write(fos);
        } finally {
            workbook.close();
        }
    }
    */
 // Méthode pour écrire les résultats dans un fichier CSV
    public static void ecrireResultat(List<ResultatComparaison> differences, String csvFilePath) {
        // Crée un FileWriter pour le fichier CSV
        try (CSVWriter writer = new CSVWriter(new FileWriter(csvFilePath))) {
            
            // Déterminer les en-têtes du CSV
            String[] headers = {"Clé-UAI", "Lib-UAI-Annelis","Champ", "Valeur SQL", "Valeur Excel", "Résultat"};
            writer.writeNext(headers);  // Écrire les en-têtes dans le CSV

            // Parcourir les différences et les écrire ligne par ligne dans le CSV
            for (ResultatComparaison difference : differences) {
                String[] line = {
                    difference.cleUAI,
                    difference.libUAI,
                    difference.champ,
                    difference.valeurSQL,
                    difference.valeurExcel,
                    difference.resultat
                };
                writer.writeNext(line);  // Écrire chaque ligne dans le CSV
            }

            System.out.println("Résultats enregistrés dans le fichier CSV : " + csvFilePath);

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Erreur lors de l'écriture dans le fichier CSV.");
        }
    }
    public static void main(String[] args) {
    	String server="dgesip-annelisbdd.in.adc.education.fr";
        String excelFilePath = "H:\\fresq\\comparaisonTMM0.xlsx"; // Remplacez par votre fichier de sortie
        String csvFilePath = "H:\\fresq\\TMM0samy.csv"; 
        String csvOut= "H:\\fresq\\result.txt";
        // Remplacez par le chemin de votre fichier CSV
        String jdbcUrl = "jdbc:mysql://"+server+":3306/annelis";
        String jdbcUser = "annelislecture";
        String jdbcPassword = "anneread%1";

        try {
            // Lire les données depuis le CSV
            Map<String, Donnee> donneesExcel = lireDepuisCSV(csvFilePath);

            // Lire les données depuis la base de données
            Map<String, Donnee> donneesSQL = lireDepuisBDD(jdbcUrl, jdbcUser, jdbcPassword);

            // Comparer les deux jeux de données
            List<ResultatComparaison> differences = comparerDonnees(donneesSQL, donneesExcel);
            System.out.println("allé jusque là");

            // Écrire les résultats dans un fichier Excel
            ecrireResultat(differences, csvOut);

            System.out.println("Comparaison terminée. Résultat dans : " + excelFilePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
