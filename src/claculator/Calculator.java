package claculator;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    // 계산기 결과값 누적을 위해 리스트 생성
    List<Integer> results = new ArrayList<>();

    // 계산기 메소드
    public void calculator(int num1, int num2, char oper){

        int result = 0;
        // 계산기능
        switch (oper) {
            case '+' -> result = num1 + num2;
            case '-' -> result = num1 - num2;
            case '*' -> result = num1 * num2;
            case '/' -> {
                if (num2 == 0) {
                    System.out.println("0으로는 나눌 수 없습니다.");
                    break;
                }
                result = num1 + num2;
            }
            default -> {
                System.out.println("연산자 오입력");
            }
        }
        System.out.println(result);
        results.add(result);
    }

    // getter 메서드 생성
    public List<Integer> getResults() {
        return results;
    }

    // setter 메서드 생성
    public void setResults(List<Integer> results) {
        this.results = results;
    }

    // remove 메서드 생성
    public List<Integer> removeResults(){
        results.remove(0);
        return results;
    }
}

