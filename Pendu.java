import java.util.Scanner;
public class Pendu {
  public static void main(Sting[] args) {
    Scanner sc = new Scanner(System.in);
    String mot = "AUBEN";
    System.out.print ("Entrer un mot :");
    String reponse = sc.nextLine().toUpperCase();
    if(reponse.equals(mot))
      System.out.println("Félicitation");
    else
    System.out.println("Vous avez perdu")
    int score = 0;
    int victoire = 0;
    if (reponse.equals(mot)){
      score = score + 10;
      victoire = victoire + 1;
    }
    System.out.println ("score : " + score);
    System.out.println ("victoire : " + victoire);
  }
}