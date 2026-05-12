// 인터페이스: 행동의 규약을 정의
interface Playable {
    void play();
}

// 부모 클래스
class Animal {
    String name;
    
    Animal(String name) {
        this.name = name;
    }
    
    void speak() {
        System.out.println(name + "이(가) 소리를 냅니다.");
    }
}

// 자식 클래스: Animal을 상속받고 Playable을 구현
class Dog extends Animal implements Playable {
    Dog(String name) {
        super(name); // 부모 생성자 호출
    }
    
    @Override
    void speak() { // 메서드 오버라이딩
        System.out.println(name + "이(가) 멍멍! 짖습니다.");
    }
    
    @Override
    public void play() {
        System.out.println(name + "이(가) 공놀이를 합니다.");
    }
}

public class AnimalAction {
    public static void main(String[] args) {
        Dog myDog = new Dog("바둑이");
        myDog.speak();
        myDog.play();
    }
}
