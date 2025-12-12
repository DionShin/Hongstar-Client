public class ClientMain {

    public static ClientSocket socket;

    public static void main(String[] args) {
        try {
            socket = new ClientSocket();
            new LoginFrame();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
