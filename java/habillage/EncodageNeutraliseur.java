package habillage;

import java.nio.charset.StandardCharsets;
import java.text.Normalizer;

public class EncodageNeutraliseur {

    // Essaie de corriger un texte mal encodé (UTF-8 lu en ISO-8859-1)
    public static String corrigerMauvaisEncodage(String s) {
        if (s == null) return null;

        // Si la chaîne contient des caractères bizarres (comme ï¿½),
        // on tente de re-interpréter les bytes comme UTF-8
        if (s.contains("ï¿½")) {
            try {
                byte[] bytes = s.getBytes(StandardCharsets.ISO_8859_1);
                String corrige = new String(bytes, StandardCharsets.UTF_8);
                return corrige;
            } catch (Exception e) {
                // En cas d'erreur, retourne la chaîne originale
                return s;
            }
        }

        return s;
    }

    // Nettoyer/remplacer les caractères indésirables (�, ?, ...)
    public static String nettoyerCaractereRemplacement(String s) {
        if (s == null) return null;

        // Remplace � et ? par rien (ou un espace)
        return s.replaceAll("[\\uFFFD?]", "")
                .trim();
    }

    // Normaliser la chaîne pour comparer en ignorant les accents, casse, espaces
    public static String normaliserPourComparaison(String s) {
        if (s == null) return "";

        // Supprimer les accents
        String temp = Normalizer.normalize(s, Normalizer.Form.NFD)
                        .replaceAll("\\p{M}", "");

        // Passage en minuscules, suppression espaces superflus
        temp = temp.toLowerCase().replaceAll("\\s+", " ").trim();

        return temp;
    }

    // Méthode principale pour "neutraliser" une chaîne
    public static String neutraliser(String s) {
        String corrige = corrigerMauvaisEncodage(s);
        String nettoye = nettoyerCaractereRemplacement(corrige);
        return normaliserPourComparaison(nettoye);
    }

    public static void main(String[] args) {
        String chaine1 = "Universitï¿½ de Chambï¿½ry";
        String chaine2 = "Universit? de Chamb?ry";

        String n1 = neutraliser(chaine1);
        String n2 = neutraliser(chaine2);

        System.out.println("Neutralisé 1 : " + n1);
        System.out.println("Neutralisé 2 : " + n2);

        if (n1.equals(n2)) {
            System.out.println("Les chaînes sont considérées égales.");
        } else {
            System.out.println("Les chaînes sont différentes.");
        }
    }
}
