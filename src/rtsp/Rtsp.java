package rtsp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.net.URI;

public class Rtsp extends RtspDemo {
    public Rtsp(URI url, int rtpRcvPort) {
        super(url, rtpRcvPort);
    }

    public Rtsp(BufferedReader RTSPBufferedReader, BufferedWriter RTSPBufferedWriter) {
        super(RTSPBufferedReader, RTSPBufferedWriter);
    }

    @Override
    public boolean play() {
        // request is only valid if client is in correct state
        if (state != State.READY) {
            log.warning("RTSP state: " + state);
            return false;
        }
        RTSPSeqNb++;  // increase RTSP sequence number for every RTSP request sent
        send_RTSP_request("PLAY");
        // Wait for the response
        log.info("Wait for response...");
        int code = parse_server_response();
        if (code == 404) {
            log.warning("File not found");
            return false;
        } else {
            state = State.PLAYING;
            log.info("New RTSP state: PLAY\n");
            return true;
        }
    }

    @Override
    public boolean pause() {
        // request is only valid if client is in correct state
        if (state != State.PLAYING) {
            log.warning("RTSP state: " + state);
            return false;
        }
        RTSPSeqNb++;  // increase RTSP sequence number for every RTSP request sent
        send_RTSP_request("PAUSE");
        // Wait for the response
        log.info("Wait for response...");
        int code = parse_server_response();
        if (code == 404) {
            log.warning("File not found");
            return false;
        } else {
            state = State.READY;
            log.info("New RTSP state: READY\n");
            return true;
        }
    }

    @Override
    public boolean teardown() {
        // request is only valid if client is in correct state
        if (state != State.PLAYING && state != State.READY) {
            log.warning("RTSP state: " + state);
            return false;
        }
        RTSPSeqNb++;  // increase RTSP sequence number for every RTSP request sent
        send_RTSP_request("TEARDOWN");
        // Wait for the response
        log.info("Wait for response...");
        int code = parse_server_response();
        if (code == 404) {
            log.warning("File not found");
            return false;
        } else {
            state = State.INIT;
            log.info("New RTSP state: INIT\n");
            return true;
        }
    }

    @Override
    public void describe() {
        send_RTSP_request("DESCRIBE");

    }

    @Override
    public void options() {

    }

    @Override
    public void send_RTSP_request(String request_type) {
        if (request_type.equals("SETUP"))
        {

        }
        else{
            try {
                RTSPBufferedWriter.write(request_type + url.toString() + "RTSP/1.0");
                RTSPBufferedWriter.write("CSeq: " + RTSPSeqNb);
                RTSPBufferedWriter.write("Session: " + RTSPid);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
