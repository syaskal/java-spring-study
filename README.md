# Java · Spring Boot 학습 저장소

SKALA 과정에서 Java와 Spring Boot를 배우며 쓴 코드를 모은 저장소입니다.

| 폴더 | 내용 |
|---|---|
| [`prac/`](prac) | **직접 작성한 실습 코드** (2026.08) |
| `01.java/` | 과정에서 제공된 Java 예제와 정답 코드 |
| `02.spring/` | 과정에서 제공된 Spring Boot 예제 (DI, AOP, JPA, Actuator 등) |

`01.java`, `02.spring`은 강의용 샘플 코드이고, 제가 작성한 코드는 `prac/`에 있습니다.
Spring Boot 실습을 바탕으로 만든 API 서버와 배포 과정은 [myfirst-api-server](https://github.com/syaskal/myfirst-api-server)에 정리했습니다.

<br>

## prac/ 실습 목록

| 주제 | 파일 | 내용 |
|---|---|---|
| 문자열 | `FormatterExample`, `StringBuilderExample` | `String.format` 정렬 출력, `StringBuilder`로 문자열 조합 |
| 동시성 | `SynchronizedExample` | 은행 계좌 동시 출금 상황에서 `synchronized`로 잔액 보호 |
| 래퍼 클래스 | `NumberBox` | 기본형과 래퍼 클래스 비교 (`==` vs `equals()`) |
| static | `StaticTest` | static 필드·상수가 저장되는 위치, static 카운터로 인스턴스 수 관리 |
| 계산기 | `Calculator` | switch 표현식, for-each, `ArithmeticException`(0으로 나누기) 처리 |
| 계산 기록 | `Calculator2` | 계산 기록 저장 구조를 배열 → `ArrayList`·`Iterator` → `HashMap`으로 바꿔 보며 컬렉션 비교 |
| 클래스·패키지 | `stock/` | 주식 클래스로 객체 생성과 상태 변경, 패키지·import |
| 인터페이스 | `stock-interface/` | `Stock` 인터페이스와 배당률을 가진 `PreferredStock` 구현 |
| 제네릭 | `generic/` | 제네릭 클래스, 상한(`? extends Number`)·하한(`? super Integer`) 와일드카드 |
| 람다 | `lambda/` | 제네릭 함수형 인터페이스를 람다로 구현, 외부 변수 캡처(effectively final) |
| 스트림 | `stream/` | `map` → `filter` → `forEach` 실행 순서를 로그로 찍어 지연 실행 확인 |
| Optional | `OptionalExample` | `null` 대신 `Optional`로 값 부재 처리 |
| 리플렉션 | `Reflection/` | 클래스·생성자·필드·메서드·파라미터 정보 조회, 커스텀 어노테이션 읽기 |
| 디자인 패턴 | `pattern/` | Builder 패턴으로 불변 `User` 객체 생성 |

<br>

## 과정 제공 예제 구성

<details>
<summary>01.java / 02.spring 목차</summary>

**01.java** — snippet, if, switch, while, for, exception, oop, collection, generic, lambda, stream, reflection, annotation, pattern, SOLID, socket

**02.spring** — start, layer, lombok, properties, DI, simple IoC container, proxy, AOP, validation, async, JPA, JPA relation, JPA transaction, OpenAPI, Actuator, exercise, HTTP API server

</details>
