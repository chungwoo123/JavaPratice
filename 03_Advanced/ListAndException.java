import java.util.ArrayList;

public class ListAndException {
    public static void main(String[] args) {
        // 1. ArrayList: 크기가 가변적인 배열 (가장 많이 쓰임)
        ArrayList<String> wishList = new ArrayList<>();
        wishList.add("Java 마스터");
        wishList.add("알고리즘 정복");

        System.out.println("현재 위시리스트: " + wishList);

        // 2. 예외 처리 (Exception Handling)
        try {
            System.out.println("3번째 항목을 확인합니다...");
            // 리스트에 없는 인덱스(2)에 접근 시도
            String item = wishList.get(2); 
            System.out.println("항목: " + item);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("에러 메시지: " + e.getMessage());
            System.out.println("에러 발생: 리스트의 범위를 벗어났습니다!");
        } finally {
            System.out.println("위시리스트 확인 작업을 종료합니다.");
        }
    }
}
