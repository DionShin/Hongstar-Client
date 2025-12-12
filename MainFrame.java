import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    CardLayout cardLayout;
    JPanel mainPanel;

    public MainFrame() {
        setTitle("메인 화면");
        setSize(400, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // 각 기능 패널 등록
        mainPanel.add(new PhotoPanel(), "PHOTO");
        mainPanel.add(new ChatPanel(), "CHAT");
        mainPanel.add(new GroupPanel(), "GROUP");
        mainPanel.add(new UserPanel(this), "USER");

        add(mainPanel, BorderLayout.CENTER);
        add(new BottomMenuPanel(cardLayout, mainPanel), BorderLayout.SOUTH);

        cardLayout.show(mainPanel, "PHOTO"); // 기본 화면
        setVisible(true);
    }
}
