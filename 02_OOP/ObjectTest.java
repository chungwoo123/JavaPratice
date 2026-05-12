class Car {
    String model;
    Car(String model) { this.model = model; }

    @Override
    public String toString() {
        return "자동차 모델: " + model;
    }
}

public class ObjectTest {
    public static void main(String[] args) {
        // 1. Object는 어떤 객체든 다 담을 수 있습니다.
        Object obj1 = new Car("Tesla");
        Object obj2 = "Hello Java"; // String도 객체이므로 가능
        Object obj3 = 100;          // 기본형인 int도 자동으로 객체화(Boxing)되어 가능

        System.out.println(obj1.toString()); // Car에서 재정의한 toString 호출
        System.out.println(obj2);            // String의 toString 호출
        System.out.println(obj3);

        // 2. 단, Object 타입인 상태에서는 자식 클래스 전용 메서드는 못 씁니다.
        // System.out.println(obj1.model); // 에러! Object에는 model이라는 필드가 없음

        // 3. 다시 Car의 기능을 쓰려면 '형변환(Casting)'이 필요합니다.
        if (obj1 instanceof Car) {
            Car myCar = (Car) obj1;
            System.out.println("다시 찾은 모델명: " + myCar.model);
        }
    }
}
