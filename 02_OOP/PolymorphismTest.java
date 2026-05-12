class Printer {
    // 1. 오버로딩 (Overloading): 이름은 같지만 매개변수 타입이나 개수가 다름
    void print(String message) {
        System.out.println("문자열 출력: " + message);
    }

    void print(int number) {
        System.out.println("숫자 출력: " + number);
    }

    void print(String message, int repeat) {
        System.out.print("반복 출력: ");
        for (int i = 0; i < repeat; i++) {
            System.out.print(message + " ");
        }
        System.out.println();
    }

    // 부모의 기본 메서드
    void showType() {
        System.out.println("나는 기본 프린터입니다.");
    }
}

class ColorPrinter extends Printer {
    // 2. 오버라이딩 (Overriding): 부모의 메서드를 자식 클래스에서 재정의
    @Override
    void showType() {
        System.out.println("나는 '컬러' 프린터입니다. (부모 메서드 재정의)");
    }
}

public class PolymorphismTest {
    public static void main(String[] args) {
        Printer p = new Printer();

        System.out.println("--- 오버로딩 테스트 ---");
        p.print("Hello Java");      // 문자열 버전 호출
        p.print(12345);             // 숫자 버전 호출
        p.print("Hi", 3);           // 반복 버전 호출

        System.out.println("\n--- 오버라이딩 테스트 ---");
        p.showType();               // 부모의 메서드 실행

        ColorPrinter cp = new ColorPrinter();
        cp.showType();              // 자식의 재정의된 메서드 실행
    }
}
