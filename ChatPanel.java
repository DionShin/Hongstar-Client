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


        sendBtn.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());
        ClientMain.chatPanel = this;
    }

    private void sendMessage() {
    try {
        String msg = inputField.getText();

        // 🔥 내가 친 채팅은 즉시 화면에 출력
        chatArea.append("나 : " + msg + "\n");

        ClientMain.socket.send("CHAT|" + msg);
        inputField.setText("");
    } catch (Exception e) {
    }
}
    public void onChatMessage(String msg) {
    String[] parts = msg.split("\\|", 3);
    chatArea.append(parts[1] + " : " + parts[2] + "\n");
    }
}
