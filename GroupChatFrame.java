import javax.swing.*;
import java.awt.*;

public class GroupChatFrame extends JFrame {

    JTextArea area;
    JTextField input;
    String roomId;

    public GroupChatFrame(String roomId) {
        this.roomId = roomId;

        setTitle("그룹 채팅: " + roomId);
        setSize(400, 400);

        area = new JTextArea();
        area.setEditable(false);
        input = new JTextField();
        JButton sendBtn = new JButton("전송");

        add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(input, BorderLayout.CENTER);
        bottom.add(sendBtn, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);

        ClientMain.socket.setMessageListener(msg -> {
            if (msg.startsWith("GROUP_CHAT")) {
                String[] p = msg.split("\\|");
                if (p[1].equals(roomId)) {
                    area.append(p[2] + " : " + p[3] + "\n");
                }
            }
        });

        sendBtn.addActionListener(e -> send());
        input.addActionListener(e -> send());

        setVisible(true);
    }

    private void send() {
        try {
            ClientMain.socket.send(
                "GROUP_CHAT|" + roomId + "|" + input.getText()
            );
            input.setText("");
        } catch (Exception e) {
        }
    }
}
