import java.io.*;
import java.net.*;

public class SimpleClient {
    public static void main(String[] args) {
        String hostname = "localhost";
        int port = 5000;

        try (Socket socket = new Socket(hostname, port)) {
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // 메시지 전송
            String myMsg = "안녕, Java 서버!";
            output.println(myMsg);
            System.out.println("서버로 보낸 메시지: " + myMsg);

            // 서버 응답 읽기
            String response = input.readLine();
            System.out.println("서버로부터 받은 응답: " + response);

        } catch (UnknownHostException ex) {
            System.out.println("서버를 찾을 수 없습니다: " + ex.getMessage());
        } catch (IOException ex) {
            System.out.println("I/O 에러: " + ex.getMessage());
        }
    }
}
