public class ResultatEtudiant {

public static void main(String[] args) {

// Vérification de la présence de l'argument
if (args.length != 1) {
System.out.println("Usage : java ResultatEtudiant <moyenne>");
return;
}

// Conversion de l'argument en nombre
double moyenne = Double.parseDouble(args[0]);

// Vérification de la validité de la moyenne
if (moyenne < 0 || moyenne > 20) {
System.out.println("Erreur : la moyenne doit être comprise entre 0 et 20.");
} else if (moyenne < 10) {
System.out.println("Résultat : Ajourné");
} else if (moyenne < 12) {
System.out.println("Résultat : Admis");
System.out.println("Mention : Passable");
} else if (moyenne < 14) {
System.out.println("Résultat : Admis");
System.out.println("Mention : Assez bien");
} else if (moyenne < 16) {
System.out.println("Résultat : Admis");
System.out.println("Mention : Bien");
} else {
System.out.println("Résultat : Admis");
System.out.println("Mention : Très bien");
}
}
}