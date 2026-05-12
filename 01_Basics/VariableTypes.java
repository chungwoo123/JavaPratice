public class VariableTypes {
    public static void main(String[] args) {
        // 1. 정수형 (Integer types)
        byte b = 127;           // 1바이트 (-128 ~ 127)
        int i = 2147483647;     // 4바이트 (가장 많이 쓰임)
        long l = 9223372036854775807L; // 8바이트 (매우 큰 수, 끝에 L 필수)

        // 2. 실수형 (Floating-point types)
        float f = 3.14f;        // 4바이트 (끝에 f 필수)
        double d = 3.1415926535; // 8바이트 (기본 실수형, 정밀도 높음)

        // 3. 문자 및 논리형
        char c = 'A';           // 2바이트 (문자 하나, 작은따옴표 사용)
        boolean isJavaFun = true; // 1바이트 (true 또는 false)

        // 4. 참조형 (Reference types)
        String name = "Antigravity"; // 문자열 (큰따옴표 사용)

        // 5. 상수 (Constants) - 한 번 정하면 바꿀 수 없음
        final double PI = 3.14159;

        // 출력 테스트
        System.out.println("정수(int): " + i);
        System.out.println("실수(double): " + d);
        System.out.println("논리(boolean): " + isJavaFun);
        System.out.println("문자열(String): " + name);
        System.out.println("상수(PI): " + PI);
    }
}
