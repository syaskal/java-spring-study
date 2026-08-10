package skala;

import skala.domain.Stock;

public class Main {
    static void printInfo(Stock stock) {
        stock.printInfo();
    }

    public static void main(String[] args) {
        // 객체 생성 (인스턴스화)
        Stock skalaEdu = new Stock("스칼라 에듀", 15000);
        Stock skalaAI = new Stock("스칼라 AI", 17500);

        // 객체 상태 변경
        skalaEdu.updatePrice(15800);
        skalaEdu.printInfo();
    }
}
