// 부모 클래스: 가전제품
class Electronics {
    String brand;

    // 부모 클래스의 생성자
    Electronics(String brand) {
        this.brand = brand;
        System.out.println("[부모] Electronics 생성자 호출 (브랜드: " + brand + ")");
    }
}

// 자식 클래스: 스마트폰
class SmartPhone extends Electronics {
    String model;

    SmartPhone(String brand, String model) {
        // 부모 클래스의 생성자를 호출 (반드시 첫 줄에 위치해야 함)
        super(brand); 
        this.model = model;
        System.out.println("[자식] SmartPhone 생성자 호출 (모델: " + model + ")");
    }

    void displayInfo() {
        System.out.println("기기 정보 -> 브랜드: " + brand + ", 모델: " + model);
    }
}

public class SuperConstructorTest {
    public static void main(String[] args) {
        System.out.println("--- 객체 생성 시작 ---");
        // 자식 클래스 인스턴스 생성
        SmartPhone myPhone = new SmartPhone("Samsung", "Galaxy S24");
        
        System.out.println("\n--- 상세 정보 출력 ---");
        myPhone.displayInfo();
    }
}
