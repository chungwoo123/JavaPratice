// 학생 정보를 담는 클래스
class Student {
    String name;      // 속성 (필드)
    int[] scores;     // 배열 사용 (점수들)

    // 생성자: 객체를 생성할 때 호출됨
    public Student(String name, int[] scores) {
        this.name = name;
        this.scores = scores;
    }

    // 메서드: 평균 점수 계산
    public double getAverage() {
        int sum = 0;
        for (int score : scores) { // 향상된 for문 (배열 순회)
            sum += score;
        }
        return (double) sum / scores.length;
    }

    // 메서드: 정보 출력
    public void printInfo() {
        System.out.println(name + " 학생의 평균 점수: " + getAverage());
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        // 1. 개별 객체 생성 (생성자 활용)
        int[] scores1 = {80, 90, 85};
        Student s1 = new Student("김철수", scores1);

        int[] scores2 = {100, 95, 90};
        Student s2 = new Student("이영희", scores2);

        // 2. 객체 배열 (클래스 타입의 배열)
        Student[] students = {s1, s2};

        System.out.println("--- 성적 발표 ---");
        for (Student s : students) {
            s.printInfo();
        }
    }
}
