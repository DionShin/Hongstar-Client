import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    JTextField idField;
    JPasswordField pwField;
    ClientSocket socket;

    public LoginFrame() {
        try {
            socket = new ClientSocket();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "서버 연결 실패");
            System.exit(0);
        }

        setTitle("로그인");
        setSize(300, 200);
        setLayout(new GridLayout(4, 1));

        idField = new JTextField();
        pwField = new JPasswordField();

        JButton loginBtn = new JButton("로그인");
        JButton signupBtn = new JButton("회원가입");

        add(new JLabel("ID"));
        add(idField);
        add(new JLabel("PASSWORD"));
        add(pwField);
        add(loginBtn);
        add(signupBtn);

        loginBtn.addActionListener(e -> login());
        signupBtn.addActionListener(e -> signup());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void login() {
        try {
            String id = idField.getText();
            String pw = new String(pwField.getPassword());

            socket.setMessageListener(msg -> {
                if (msg.equals("LOGIN_OK")) {
                    JOptionPane.showMessageDialog(this, "로그인 성공");
                    this.dispose();
                    new MainFrame();
                } else if (msg.equals("LOGIN_FAIL")) {
                    JOptionPane.showMessageDialog(this, "로그인 실패");
                }
            });

            socket.send("LOGIN|" + id + "|" + pw);


            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void signup() {
        String id = JOptionPane.showInputDialog("ID 입력");
        String pw = JOptionPane.showInputDialog("PW 입력");
        String name = JOptionPane.showInputDialog("이름 입력");

        try {
            socket.setMessageListener(msg -> {
            if (msg.equals("SIGNUP_OK")) {
                JOptionPane.showMessageDialog(this, "회원가입 성공");
            } else if (msg.equals("SIGNUP_FAIL")) {
                JOptionPane.showMessageDialog(this, "회원가입 실패");
            }
        });

        socket.send("SIGNUP|" + id + "|" + pw + "|" + name);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
