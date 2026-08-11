// 다음 요청에 따라 코드를 작성해봅시다.
// List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
// 를 Stream의 입력으로 사용해서
// 1. n*2 로 리턴하는 method map()을 등록해라
// 2. map 처리 결과값이 n > 5 이 값만 Stream 처리되도록 filter()를 설정해라
// 3. forEach를 이용해서 Stream을 통해 전달된 숫자를 프린트해라

import java.util.List;

public class StreamMain {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        numbers.stream()
                .map(n -> {
                    System.out.println("Mapping: " + n);
                    return n * 2;
                })
                .filter(n -> {
                    System.out.println("Filtering: " + n);
                    return n > 5;
                })
                .forEach(n -> System.out.printf(" ## forEach: %d %n%n", n));
    }
    
}
