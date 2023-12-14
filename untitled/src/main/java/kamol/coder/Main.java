package kamol.coder;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

public class GameBot extends TelegramLongPollingBot {

    @Override
    public String getBotUsername() {
        return "YourBotUsername"; // @ bilan emas
    }

    @Override
    public String getBotToken() {
        return "YOUR_TOKEN_HERE"; // BotFather bergan token
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String text = update.getMessage().getText();
            String chatId = update.getMessage().getChatId().toString();

            if (text.equals("/start")) {
                sendText(chatId, "Salom! 🎮 Men interaktiv o‘yinlar botiman.\n" +
                        "Quyidagilardan birini tanlang:\n" +
                        "1️⃣ Son topish o‘yini\n" +
                        "2️⃣ Tosh–Qaychi–Qog‘oz\n" +
                        "3️⃣ Quiz");
            } else {
                sendText(chatId, "Siz yozdingiz: " + text);
            }
        }
    }

    private void sendText(String chatId, String text) {
        SendMessage message = new SendMessage(chatId, text);
        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws Exception {
        TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
        botsApi.registerBot(new GameBot());
    }
}
