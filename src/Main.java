public class Main {
    public static void main(String[] args) {
        // 1. Создаём биржу
        Portal portal = new Portal("KworkKZ");

        // 2. Создаём два заказа
        JobListing job1 = new JobListing("Сделать сайт-визитку", 150.0);
        JobListing job2 = new JobListing("Написать Telegram-бота", 300.0);

        // 3. Создаём двух фрилансеров
        Freelancer f1 = new Freelancer("Алихан", "Web-разработка", 15.0);
        Freelancer f2 = new Freelancer("Максим", "Python / Боты", 25.0);

        // 4. Публикуем заказы на бирже и выводим всё в консоль
        portal.postJob(job1);
        portal.postJob(job2);
        System.out.println("Всего заказов на бирже: " + portal.getTotalJobs());
        System.out.println("---");

        job1.displayInfo();
        job2.displayInfo();
        f1.displayInfo();
        f2.displayInfo();
        System.out.println("---");

        // 5. Сравниваем объекты (обязательный пункт задания!)
        if (job1.getBudget() > job2.getBudget()) {
            System.out.println("Заказ \"" + job1.getTitle() + "\" дороже, чем \"" + job2.getTitle() + "\"");
        } else {
            System.out.println("Заказ \"" + job2.getTitle() + "\" дороже, чем \"" + job1.getTitle() + "\"");
        }

        if (f1.getHourlyRate() < f2.getHourlyRate()) {
            System.out.println(f1.getName() + " берет за час меньше, чем " + f2.getName());
        } else {
            System.out.println(f2.getName() + " берет за час меньше, чем " + f1.getName());
        }
        System.out.println("---");

        // 6. Назначаем исполнителей на заказы
        portal.assignJob(job1, f1);
        portal.assignJob(job1, f2); // проверка: второй раз закрытый заказ взять нельзя
    }
}