import java.util.Scanner;

public class ExerciceCinema {
    public static void main(String[] args) throws Exception {

        //on déclare la variable
        int age = 14;
        boolean accompagne = true;
        boolean interdit = false;

        //on vérifie l'age de la personne 
        if (interdit) {
          System.out.println("Entrée refusée");
        } 
          else if ( age >= 14 ) {
            System.out.println("Entrée autorisée");
        } else if (age < 14 && accompagne) {
            System.out.println("Entrée autorisée");
        } else {
            System.out.println("Entrée refusée");
        }
