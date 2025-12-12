import java.io.*;
import java.net.Socket;


public class ClientSocket {


    public interface MessageListener {
    void onMessage(String msg);
}
    Socket socket;
    BufferedReader in;
    BufferedWriter out;
    MessageListener listener;

    public ClientSocket() throws Exception {
        socket = new Socket("localhost", 9999);
        in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
        out = new BufferedWriter(
                new OutputStreamWriter(socket.getOutputStream()));

        // 서버 메시지 수신 스레드 시작
        new Thread(() -> {
            try {
                while (true) {
                    String msg = in.readLine();
                    if (listener != null) {
                        listener.onMessage(msg);
                    }
                }
            } catch (Exception e) {
            }
        }).start();
    }

    public void setMessageListener(MessageListener listener) {
        this.listener = listener;
    }

    public void send(String msg) throws Exception {
        out.write(msg + "\n");
        out.flush();
    }
}
