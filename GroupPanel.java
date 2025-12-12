import javax.swing.*;
import java.awt.*;

public class GroupPanel extends JPanel {

    JList<String> roomList;
    DefaultListModel<String> model;

    public GroupPanel() {
        setLayout(new BorderLayout());

        model = new DefaultListModel<>();
        roomList = new JList<>(model);

        JButton refreshBtn = new JButton("새로고침");
        JButton createBtn = new JButton("그룹 생성");
        JButton joinBtn = new JButton("입장");

        JPanel top = new JPanel();
        top.add(refreshBtn);
        top.add(createBtn);
        top.add(joinBtn);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(roomList), BorderLayout.CENTER);

        refreshBtn.addActionListener(e -> loadRooms());
        createBtn.addActionListener(e -> createRoom());
        joinBtn.addActionListener(e -> joinRoom());

        loadRooms();
        ClientMain.groupPanel = this;
    }

    private void loadRooms() {
        try {
            ClientMain.socket.send("GROUP_LIST");
            
        } catch (Exception e) {
        }
    }

    private void createRoom() {
        String roomId = JOptionPane.showInputDialog("그룹 이름 입력");
        try {
            ClientMain.socket.send("GROUP_CREATE|" + roomId);
            loadRooms();
        } catch (Exception e) {
        }
    }

    private void joinRoom() {
        String roomId = roomList.getSelectedValue();
        if (roomId == null) return;

        try {
            ClientMain.socket.send("GROUP_JOIN|" + roomId);
            new GroupChatFrame(roomId);
        } catch (Exception e) {
        }
    }
    public void onGroupList(String msg) {
    model.clear();

    String[] parts = msg.split("\\|", 2);
    if (parts.length < 2 || parts[1].isEmpty()) return;

    String[] rooms = parts[1].split(",");
    for (String r : rooms) {
        model.addElement(r);
    }
}
}
