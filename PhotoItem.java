import javax.swing.*;

public class PhotoItem extends JPanel {

    public PhotoItem(String path) {
        add(new JLabel(new ImageIcon(path)));
    }
}
