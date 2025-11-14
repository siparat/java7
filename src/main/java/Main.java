import integration.telegram.TelegramBot;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import springboot.App;

public class Main {
    final static String botToken = "8565067023:AAH-UvSX5Mr0CPNEmWsTsTRIpvLvUgo8AQI";

    public static void main(String[] args) {
        Main.startBot();
    }

    private static void startBot() {
        try (TelegramBotsLongPollingApplication botsApplication = new TelegramBotsLongPollingApplication()) {
            botsApplication.registerBot(Main.botToken, new TelegramBot(Main.botToken));
            System.out.println("Бот запущен");
            Thread.currentThread().join();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
