import javax.swing.*;
import java.awt.*;

public class GroupChatFrame extends JFrame {

    JTextArea area;
    JTextField input;
    String roomId;
static GroupChatFrame current;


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

    

        sendBtn.addActionListener(e -> send());
        input.addActionListener(e -> send());

        setVisible(true);
        current = this;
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
    public static void onGroupChat(String msg) {
    if (current == null) return;

    String[] p = msg.split("\\|", 4);
    // GROUP_CHAT|roomId|sender|message

    if (!p[1].equals(current.roomId)) return;

    current.area.append(p[2] + " : " + p[3] + "\n");
}
}
