package claculator;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String exit = " ";
        Calculator calculator = new Calculator();

        // 반복문을 사용하여 exit 입력 받기전까지 무한 계산
        while (!exit.equals("exit")) {

            // 2개의 양수를 입력 받기
            // 첫번째 양수 입력
            System.out.print("첫 번째 숫자 입력: ");
            int num1 = sc.nextInt();
            sc.nextLine();
            // 양수 검증
            if (num1 < 0) {
                System.out.println("0과 양수를 입력하세요.");
            }

            // 두번째 양수 입력
            System.out.print("두 번째 숫자 입력: ");
            int num2 = sc.nextInt();
            sc.nextLine();
            // 양수 검증
            if (num2 < 0) {
                System.out.println("0보다 큰 수를 입력하세요.");
            }
            // 사착연산 입력 받기
            System.out.print("연산자 입력: ");
            char oper = sc.nextLine().charAt(0);

            // 계산기 메소드에 정보 넘겨주기
            calculator.calculator(num1, num2, oper);

            // getter 사용
            System.out.println("계산기 내역" + calculator.getResults());

            // remove 사용
            System.out.println("처음 결과 지우기 yes 또는 아무거나");
            String remove = sc.nextLine();
            if (remove.equals("yes")) calculator.removeResults();
            System.out.println(calculator.getResults());

            System.out.print("더 계산 하시겠습니까? exit 또는 아무거나");
            exit = sc.nextLine();

        }
    }
}
