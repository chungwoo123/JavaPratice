import java.io.*;
import java.net.*;

public class SimpleServer {
    public static void main(String[] args) {
        int port = 5000;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("서버가 시작되었습니다. 포트: " + port);
            System.out.println("한 번의 요청을 처리하고 종료하도록 설정되었습니다.");

            // 클라이언트 접속 대기
            Socket socket = serverSocket.accept();
            System.out.println("클라이언트가 연결되었습니다.");

            // 데이터 주고받기 위한 스트림 생성
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            // 클라이언트 메시지 읽고 다시 보내기
            String message = input.readLine();
            System.out.println("클라이언트 메시지: " + message);
            output.println("서버 응답: " + message);

            socket.close(); 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
