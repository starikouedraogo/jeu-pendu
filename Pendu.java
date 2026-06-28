import java.util.Scanner;
public class Pendu {
  public static void main(Sting[] args) {
    Scanner sc = new Scanner(System.in);
    BanqueMots banque = new BanqueMots();
    String mot = banque.tirerMotAuHasard();
    System.out.print ("Entrer un mot :");
    String reponse = sc.nextLine().toUpperCase();
    if(reponse.equals(mot))
      System.out.println("Félicitation");
    else
    System.out.println("Vous avez perdu")
  }
}