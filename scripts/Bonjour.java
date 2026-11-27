void main() {
    String prenom = IO.readln("prénom: ");
    int age = 2026 - Integer.parseInt(IO.readln("année de naissance: "));

    IO.println("Bonjour " + prenom + ", tu as (ou tu auras cette année) " + age + " ans");
}