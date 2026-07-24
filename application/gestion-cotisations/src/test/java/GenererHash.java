import org.mindrot.jbcrypt.BCrypt;

public class GenererHash {
    public static void main(String[] args) {
        String motDePasse = "Admin1234";
        String hash = BCrypt.hashpw(motDePasse, BCrypt.gensalt());
        System.out.println("Hash généré : " + hash);
        
        // Vérification
        boolean ok = BCrypt.checkpw(motDePasse, hash);
        System.out.println("Vérification : " + ok);
    }
}