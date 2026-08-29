public class Main {
    // Метод для задания 1
    public static void liptYear  (int year) {

        System.out.println("Задача №1");

        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(year + " год - високосный год");
        } else {
            System.out.println(year + " год - невисокосный год");
        }
    }

    // Метод для задания 2
    public static void softwareDefinition(int clientDeviceYear, int clientOS) {

        System.out.println("Задача №2");

        if (clientDeviceYear < 2015 && clientOS == 0) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientDeviceYear < 2015 && clientOS == 1) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientDeviceYear >= 2015 && clientOS == 0) {
            System.out.println("Установите обычную версию для iOS");
        } else if (clientDeviceYear >= 2015 && clientOS == 1) {
            System.out.println("Установите обычную версию для Android");
        }
    }

    public static int calculationOfDelivery(int deliveryDistance) {

        System.out.println("Задача №3");
        int deliveryDays = 1;
    System.out.println("Потребуется дней: " + deliveryDays);
    if (deliveryDistance >= 0 && deliveryDistance <= 20) {
        return deliveryDays;
    } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
        deliveryDays += deliveryDays;
        return deliveryDays;
    } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
        deliveryDays = deliveryDays + 2;
        return deliveryDays;
    } else {
        System.out.println("Доставка недоступна на расстояние более 100 км");
        return -1;
    }
}





    public static void main(String[] args) {
        System.out.println("Задание 1");
        liptYear(2025);

        System.out.println("Задание 2");
        softwareDefinition(2015, 0);

        System.out.println("Задание 3");
        calculationOfDelivery(500);
    }
}

