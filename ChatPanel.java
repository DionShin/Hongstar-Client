import javax.swing.*;
import java.awt.*;

public class ChatPanel extends JPanel {

    JTextArea chatArea;
    JTextField inputField;

    public ChatPanel() {
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        inputField = new JTextField();
        JButton sendBtn = new JButton("전송");

        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(inputField, BorderLayout.CENTER);
        bottom.add(sendBtn, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);

        // 서버 메시지 수신 처리
        ClientMain.socket.setMessageListener(msg -> {
            if (msg.startsWith("CHAT")) {
                String[] parts = msg.split("\\|");
                chatArea.append(parts[1] + " : " + parts[2] + "\n");
            }
        });

        sendBtn.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());
    }

    private void sendMessage() {
        try {
            String msg = inputField.getText();
            ClientMain.socket.send("CHAT|" + msg);
            inputField.setText("");
        } catch (Exception e) {
        }
    }
}
