public class ClientMain {

    public static ClientSocket socket;

    // 화면들이 참조할 전역 상태
    public static ChatPanel chatPanel;
    public static PhotoPanel photoPanel;
    public static GroupPanel groupPanel;

    public static void main(String[] args) {
        try {
            socket = new ClientSocket();

            // 🔥 메시지 리스너는 여기서 단 한 번만 설정
            socket.setMessageListener(msg -> {

                if (msg.startsWith("CHAT|")) {
                    if (chatPanel != null) {
                        chatPanel.onChatMessage(msg);
                    }
                }

                else if (msg.startsWith("PHOTO")) {
                    if (photoPanel != null) {
                        photoPanel.onPhotoMessage(msg);
                    }
                }

                else if (msg.startsWith("GROUP_LIST")) {
                    if (groupPanel != null) {
                        groupPanel.onGroupList(msg);
                    }
                }

                else if (msg.startsWith("GROUP_CHAT")) {
                    GroupChatFrame.onGroupChat(msg);
                }
            });

            new LoginFrame();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}