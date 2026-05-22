package confclient;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import conference.ConferenceInfo;
import conference.Conferee;

public class ConferenceClient {
    public static void main(String[] args) {
        try {
            String name = "ConferenceInfoService";
            String host = (args.length > 0) ? args[0] : "localhost";

            System.out.println("Підключення до сервера конференції: " + host);
            Registry registry = LocateRegistry.getRegistry(host);
            ConferenceInfo service = (ConferenceInfo) registry.lookup(name);


            // 1. Створення тестового учасника (імітація заповнення полів форми)
            Conferee newConferee = new Conferee(
                    "Іван",
                    "Іванов",
                    "ФТФ",
                    "Розподілені системи на Java RMI",
                    "ivanov@ftf.edu.ua"
            );

            System.out.println("Надсилання даних для реєстрації...");
            boolean isRegistered = service.registerConferee(newConferee);

            if (isRegistered) {
                System.out.println("[УСПІХ] Учасника успішно зареєстровано!");
            } else {
                System.out.println("[ВІДХИЛЕНО] Не вдалося зареєструвати учасника.");
            }

            // 2. Отримання та виведення повного XML-звіту від сервера
            System.out.println("\nЗапитуємо XML-звіт з сервера:");
            String xmlReport = service.getConfereesAsXml();

            System.out.println("==================================================");
            System.out.println(xmlReport);
            System.out.println("==================================================");

        } catch (Exception e) {
            System.err.println("Помилка на стороні клієнта:");
            e.printStackTrace();
        }
    }
}
