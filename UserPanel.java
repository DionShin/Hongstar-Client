import javax.swing.*;

public class UserPanel extends JPanel {

    public UserPanel(JFrame parent) {

        JButton logoutBtn = new JButton("로그아웃");

        logoutBtn.addActionListener(e -> {
            parent.dispose();       // 메인 화면 종료
            new LoginFrame();       // 로그인 화면 복귀
        });

        add(new JLabel("사용자 관리 화면"));
        add(logoutBtn);
    }
}
