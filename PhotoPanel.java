import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;

public class PhotoPanel extends JPanel {

    JPanel feed;

    public PhotoPanel() {
        setLayout(new BorderLayout());

        JButton uploadBtn = new JButton("사진 등록");
        add(uploadBtn, BorderLayout.NORTH);

        feed = new JPanel();
        feed.setLayout(new BoxLayout(feed, BoxLayout.Y_AXIS));

        add(new JScrollPane(feed), BorderLayout.CENTER);

        uploadBtn.addActionListener(e -> upload());

        // 서버에서 사진 이벤트 수신
        ClientMain.socket.setMessageListener(msg -> {
            if (msg.startsWith("PHOTO_NEW")) {
                String file = msg.split("\\|")[1];
                addPhoto(file);
            }
        });

        loadPhotos();
    }

    private void loadPhotos() {
        try {
            ClientMain.socket.send("PHOTO_LIST");
        } catch (Exception e) {
        }
    }

    private void upload() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File file = chooser.getSelectedFile();
                byte[] data = Files.readAllBytes(file.toPath());

                ClientMain.socket.send(
                    "PHOTO_UPLOAD|" + file.getName() + "|" + data.length
                );
                ClientMain.socket.send(new String(data));
            } catch (Exception e) {
            }
        }
    }

    private void addPhoto(String fileName) {
        ImageIcon icon = new ImageIcon("photos/" + fileName);
        JLabel label = new JLabel(icon);
        feed.add(label);
        revalidate();
    }
}
