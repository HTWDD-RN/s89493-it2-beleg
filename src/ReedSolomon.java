import com.google.zxing.common.reedsolomon.*;

public class ReedSolomon {

    public static void main(String[] args) {

        GenericGF gf = GenericGF.QR_CODE_FIELD_256;

        ReedSolomonEncoder encoder = new ReedSolomonEncoder(gf);
        ReedSolomonDecoder decoder = new ReedSolomonDecoder(gf);

        System.out.println("ZXing erfolgreich eingebunden!");

    }
}