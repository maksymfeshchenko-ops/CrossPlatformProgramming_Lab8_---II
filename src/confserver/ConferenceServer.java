package confserver;

import java.io.FileWriter;
import java.io.IOException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import conference.ConferenceInfo;
import conference.Conferee;

public class ConferenceServer implements ConferenceInfo {

    // Тимчасове сховище учасників у пам'яті сервера
    private final List<Conferee> confereesList;

    public ConferenceServer() {
        super();
        this.confereesList = new ArrayList<>();
    }

    @Override
    public synchronized boolean registerConferee(Conferee conferee) throws RemoteException {
        if (conferee == null) return false;
        confereesList.add(conferee);
        System.out.println("[СЕРВЕР] Зареєстровано учасника: " + conferee.getName() + " " + conferee.getFamilyName());

        // Автоматично зберігаємо оновлений список у файл на диску сервера
        saveToXmlFile("conferees_backup.xml");
        return true;
    }

    @Override
    public synchronized String getConfereesAsXml() throws RemoteException {
        System.out.println("[СЕРВЕР] Запит на отримання XML списку учасників.");
        return buildXmlString();
    }

    // Метод генерації XML-рядка (як вимагає методичка)
    private String buildXmlString() {
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"Windows-1251\" standalone=\"no\"?>\n");
        xml.append("<RegisteredConferees>\n");

        for (Conferee c : confereesList) {
            xml.append("  <Conferee>\n");
            xml.append("    <name>").append(c.getName()).append("</name>\n");
            xml.append("    <familyName>").append(c.getFamilyName()).append("</familyName>\n");
            xml.append("    <placeOfWork>").append(c.getPlaceOfWork()).append("</placeOfWork>\n");
            xml.append("    <reportTitle>").append(c.getReportTitle()).append("</reportTitle>\n");
            xml.append("    <email>").append(c.getEmail()).append("</email>\n");
            xml.append("  </Conferee>\n");
        }
        xml.append("</RegisteredConferees>");
        return xml.toString();
    }

    // Локальне збереження XML на диск сервера
    private void saveToXmlFile(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(buildXmlString());
            System.out.println("[СЕРВЕР] Дані успішно резервовано у файл: " + filename);
        } catch (IOException e) {
            System.err.println("[ПОМИЛКА] Не вдалося зберегти XML файл: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            String name = "ConferenceInfoService";
            ConferenceServer server = new ConferenceServer();

            ConferenceInfo stub = (ConferenceInfo) UnicastRemoteObject.exportObject(server, 0);

            Registry registry;
            try {
                registry = LocateRegistry.createRegistry(1099);
            } catch (RemoteException e) {
                registry = LocateRegistry.getRegistry(1099);
            }

            registry.rebind(name, stub);
            System.out.println("ConferenceServer успішно запущено. Очікування реєстрацій...");
        } catch (Exception e) {
            System.err.println("Помилка запуска ConferenceServer:");
            e.printStackTrace();
        }
    }
}
