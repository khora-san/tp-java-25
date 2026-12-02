package fr.tp.n3;

public record Auteur(String prenom, String nom, String pays) {
    public Auteur {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        if (prenom.isBlank()) {
            prenom = null;
        }
    }

    public String nomComplet() {
        if (prenom == null) {
            return "Anonyme";
        }
        return prenom + " " + nom;
    }
}

//static void main() {
//    Auteur auteur = new Auteur("", "Fandos", "France");
//    Auteur auteur2 = new Auteur("Bidule", "Truc", "France");
//    System.out.println(auteur.toString());
//    System.out.println(auteur.nomComplet());
//    System.out.println(auteur2.nomComplet());
//
//}
