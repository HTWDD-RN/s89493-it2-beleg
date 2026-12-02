package rtp;

import java.util.HashMap;
import java.util.List;

public class FecHandler extends FecHandlerDemo {
    public FecHandler(int size) {
        super(size);
    }

    public FecHandler(boolean useFec) {
        super(useFec);
    }

    @Override
    boolean checkCorrection(int nr, HashMap<Integer, RtpPacket> mediaPackets) {
        if (!fecList.containsKey(nr)) {
            return false;
        }

        List<Integer> list = fecList.get(nr);
        int missing = 0;
        for (int i = 0; i < list.size(); i++) {
            int packetNr = list.get(i);
            if (!mediaPackets.containsKey(packetNr)){
                missing++;
            };
        }

        return missing == 1;
    }

    @Override
    RtpPacket correctRtp(int nr, HashMap<Integer, RtpPacket> mediaPackets) {
        FecPacket fecPacket = fecStack.get(fecNr.get(nr));
        List<Integer> list = fecList.get(nr);

        for (int i = 0; i < list.size(); i++) {

            int packetNr = list.get(i);
            RtpPacket rtp = mediaPackets.get(packetNr);

            if (rtp != null) {
                fecPacket.addRtp(rtp);
            }
        }

        return fecPacket.getLostRtp(nr);
    }
}
