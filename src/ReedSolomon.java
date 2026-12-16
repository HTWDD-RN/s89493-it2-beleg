import com.google.zxing.common.reedsolomon.*;
import java.util.Arrays;

public class ReedSolomon {

    public static void main(String[] args) {

        // Infowort aus der s-89493 % 8
        int[] infowort = {0, 1, 4, 1, 3};
        System.out.println("Infowort: " + Arrays.toString(infowort));

        // GF(8)
        GenericGF gf = new GenericGF(0b1011, 8, 1);

        // Encoder erstellen
        ReedSolomonEncoder encoder = new ReedSolomonEncoder(gf);

        // 5 Informationssymbole + 2 Paritätssymbole
        int[] codewort = new int[7];
        System.arraycopy(infowort, 0, codewort, 0, 5);
        encoder.encode(codewort, 2);
        System.out.println("Codewort: " + Arrays.toString(codewort));

        // Auslöschungspositionen
        int pos1 = 9 % 7;
        int pos2 = 3 % 7;

        System.out.println("Auslöschungspositionen: " + pos1 + ", " + pos2);

        // Symbole löschen
        int[] geloescht = codewort.clone();

        geloescht[pos1] = -1;
        geloescht[pos2] = -1;

        System.out.println("Codewort mit Auslöschung: " + Arrays.toString(geloescht));

    }
}