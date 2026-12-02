package fr.tp.n3;

import java.util.Objects;

public class Livre {
    private final String titre;
    private final String auteur;
    private double prix;
    private int stock;
    private String isbn;

    public Livre(String titre, String auteur, double prix, int stock, String isbn) throws IllegalArgumentException {
        if (titre == null || titre.isBlank()) {
            throw new IllegalArgumentException("Le titre ne peut pas être vide");
        }
        if (prix < 0) {
            throw new IllegalArgumentException("Le prix ne peut pas être négatif");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Le prix ne peut pas être négatif");
        }
        if (isbn == null || isbn.length() != 13 || !isbn.matches("^\\d+$")) {
            throw new IllegalArgumentException("L'ISBN doit être composé de 13 chiffres exactement");
        }

        this.titre = titre;
        this.auteur = auteur;
        this.prix = prix;
        this.stock = stock;
        this.isbn = isbn;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public double getPrix() {
        return prix;
    }

    public int getStock() {
        return stock;
    }

    public void setPrix(double prix) {
        if (prix < 0) {
            throw new IllegalArgumentException("Le prix ne peut pas être négatif");
        }
        this.prix = prix;
    }

    @Override
    public String toString() {
        return titre + " (" + auteur + ")" + " - " + String.format("%.2f", prix) + " €";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Livre livre)) return false;
        return Objects.equals(isbn, livre.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(isbn);
    }

    public boolean estDisponible() {
        return this.stock != 0;
    }

    public void ajouterAuStock(int quantite) {
        this.stock += quantite;
    }

    public boolean retirerDuStock(int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité ne peut pas être négative");
        }
        if (this.stock - quantite < 0)
            return false;

        this.stock -= quantite;
        return true;
    }

    // pour tester en direct...
    static void main() {
        Livre bouq1 = new Livre("La Procrastination Pour les Nuls", "Jeremie Fandos", 25, 0, "1234567890123");
        System.out.println(bouq1.toString());

        //bouq1.setPrix(-25); // output: Le prix ne peut pas être négatif
        System.out.println(bouq1.estDisponible());

        System.out.println("stock inital: " + bouq1.stock);
        bouq1.ajouterAuStock(10);
        System.out.println("stock ensuite (+10): " + bouq1.stock);
        boolean isRetire = bouq1.retirerDuStock(40);
        System.out.println("stock final (-40): " + bouq1.stock);

    }
}
