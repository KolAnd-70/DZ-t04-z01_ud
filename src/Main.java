public class Main {
    public static void main(String[] args) {
        BonusMilesService service = new BonusMilesService();

        // Тест 1: базовый случай (пример из задания)
        int price1 = 10_000;
        int miles1 = service.calculate(price1);
        System.out.println("Цена: " + price1 + " руб. -> Мили: " + miles1);

        // Тест 2: цена не делится на 20 без остатка
        int price2 = 250;
        int miles2 = service.calculate(price2);
        System.out.println("Цена: " + price2 + " руб. -> Мили: " + miles2);

        // Тест 3: цена меньше 20 рублей
        int price3 = 15;
        int miles3 = service.calculate(price3);
        System.out.println("Цена: " + price3 + " руб. -> Мили: " + miles3);

        // Тест 4: цена ровно 20 рублей
        int price4 = 20;
        int miles4 = service.calculate(price4);
        System.out.println("Цена: " + price4 + " руб. -> Мили: " + miles4);

        // Тест 5: нулевая цена
        int price5 = 0;
        int miles5 = service.calculate(price5);
        System.out.println("Цена: " + price5 + " руб. -> Мили: " + miles5);
    }
}