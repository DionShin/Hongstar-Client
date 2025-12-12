import javax.swing.*;
import java.awt.*;

public class BottomMenuPanel extends JPanel {

    public BottomMenuPanel(CardLayout cardLayout, JPanel targetPanel) {

        setLayout(new GridLayout(1, 4));

        JButton photoBtn = new JButton("사진");
        JButton chatBtn = new JButton("채팅");
        JButton groupBtn = new JButton("그룹");
        JButton userBtn = new JButton("관리");

        add(photoBtn);
        add(chatBtn);
        add(groupBtn);
        add(userBtn);

        photoBtn.addActionListener(e ->
                cardLayout.show(targetPanel, "PHOTO"));

        chatBtn.addActionListener(e ->
                cardLayout.show(targetPanel, "CHAT"));

        groupBtn.addActionListener(e ->
                cardLayout.show(targetPanel, "GROUP"));

        userBtn.addActionListener(e ->
                cardLayout.show(targetPanel, "USER"));
    }
}
