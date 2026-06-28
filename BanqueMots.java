import java.util.Random;
public class BanqueMots {
    String[] mots = {
        "AUBEN",
        "FASO",
        "MAISON",
        "HOPITAL",
        "HOTEL"
    };
    public String tirerMotAuHasard()
    {
        Random r = new Random(); 
       return mots[r.nextInt(mots.length)];
    }
}