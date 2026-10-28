package rtsp;

import video.VideoMetadata;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.StringWriter;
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
        // Check response for error (200 OK)
        if (code != 200) {
            log.warning("PLAY error: " + code);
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
        // Check response for error (200 OK)
        if (code != 200) {
            log.warning("PAUSE error: " + code);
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
        // Check response for error (200 OK)
        if (code != 200) {
            log.warning("TEARDOWN error: " + code);
            return false;
        } else {
            state = State.INIT;
            log.info("New RTSP state: INIT\n");
            return true;
        }
    }

    @Override
    public void describe() {
        RTSPSeqNb++;  // increase RTSP sequence number for every RTSP request sent
        send_RTSP_request("DESCRIBE");

        // Wait for the response
        log.info("Wait for response...");


        int code = parse_server_response();
        // Check response for error (200 OK)
        if (code != 200) {
            log.warning("DESCRIBE error: " + code);
        }
    }

    @Override
    public void options() {
        RTSPSeqNb++;  // increase RTSP sequence number for every RTSP request sent
        send_RTSP_request("OPTIONS");

        // Wait for the response
        log.info("Wait for response...");

        int code = parse_server_response();
        // Check response for error (200 OK)
        if (code != 200) {
            log.warning("OPTIONS error: " + code);
        }
    }

    @Override
    public void send_RTSP_request(String request_type) {
        // Initialize request URL from the base URL
        String requestURL = url.toString();

        // Adjust the URL format based on the specific request type
        if (request_type.equals("OPTIONS")) {
            requestURL = "*";
        } else if (request_type.equals("SETUP")) {
            requestURL += "/trackID=0";
        }

        // Build the initial request line and sequence number header
        String request = request_type + " " + requestURL + " RTSP/1.0" + CRLF + "CSeq: " + RTSPSeqNb + CRLF;

        // Append method-specific headers for SETUP and Session for active sessions
        if (request_type.equals("SETUP")) {
            request += "Transport: RTP/AVP;unicast;client_port=" + RTP_RCV_PORT + "-" + (RTP_RCV_PORT + 1) + CRLF;
        } else if (!RTSPid.equals("0")) {
            request += "Session: " + RTSPid + CRLF;
        }

        // empty line the signal the end of the RTSP headers
        request += CRLF;

        // Log the constructed request and send it over the BufferedWriter
        try {
            log.info("RTSP-request:\n" + request);

            RTSPBufferedWriter.write(request);
            RTSPBufferedWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException("Error sending RTSP-request", e);
        }
    }

    @Override
    String getDescribe(VideoMetadata meta, int RTP_dest_port) {
        StringWriter rtspHeader = new StringWriter();
        StringWriter rtspBody = new StringWriter();

        // Write the body first, so we can get the size later

        // Session description
        // v=  (protocol version)
        // o=  (owner/creator and session identifier).
        // s=  (session name)
        rtspBody.write("v=0" + CRLF);
        rtspBody.write("o=- 0 0 IN IP4 0.0.0.0" + CRLF);
        rtspBody.write("s=RTSP-Streaming" + CRLF);
        rtspBody.write("i=Beispielvideo" + CRLF);

        // Time description
        // t= (time the session is active)
        rtspBody.write("t=0 0" + CRLF);
        // Stream control
        rtspBody.write("a=control:????" + CRLF);

        // Media description
        // m=  (media name and transport address)
        // MJPEG
        rtspBody.write("m=video 0 RTP/AVP " + MJPEG_TYPE + CRLF);
        rtspBody.write("a=control:trackID=0" + CRLF);
        rtspBody.write("a=rtpmap:" + MJPEG_TYPE + " JPEG/90000" + CRLF);
        // rtspBody.write("a=mimetype:string;\"video/mjpeg\"" + CRLF);
        rtspBody.write("a=framerate:" + meta.getFramerate() + CRLF);
        // H.264
        rtspBody.write("m=video 0 RTP/AVP 96" + CRLF);
        rtspBody.write("a=rtpmap:96 H264/90000" + CRLF);
        rtspBody.write("a=fmtp:96 packetization-mode=1" + CRLF);
        rtspBody.write("a=control:trackID=1" + CRLF);
        // G.711
        rtspBody.write("m=audio 0 RTP/AVP 0" + CRLF);
        rtspBody.write("a=rtpmap:0 PCMU/8000" + CRLF);
        rtspBody.write("a=control:trackID=2" + CRLF);

        rtspBody.write("a=range:npt=0-");
        if (meta.getDuration() > 0.0) {
            rtspBody.write(Double.toString(meta.getDuration()));
        }
        rtspBody.write(CRLF);

        // rtspHeader.write("Content-Base: " + VideoFileName + CRLF);
        rtspHeader.write("Content-Type: " + "application/sdp" + CRLF);
        rtspHeader.write("Content-Length: " + rtspBody.toString().length() + CRLF);
        rtspHeader.write(CRLF);

        return rtspHeader + rtspBody.toString();
    }
}
