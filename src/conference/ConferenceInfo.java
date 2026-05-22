package conference;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ConferenceInfo extends Remote {
    // Метод для реєстрації нового учасника
    boolean registerConferee(Conferee conferee) throws RemoteException;

    // Метод для отримання всього списку у форматі XML рядка
    String getConfereesAsXml() throws RemoteException;
}
