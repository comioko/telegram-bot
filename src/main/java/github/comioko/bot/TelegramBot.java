package github.comioko.bot;

import github.comioko.config.BotConfig;
import github.comioko.dispatcher.UpdateDispatcher;
import jakarta.annotation.Resource;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import org.telegram.telegrambots.longpolling.starter.SpringLongPollingBot;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.botapimethods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.botapimethods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendDocument;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageMedia;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

/**
 * @author comioko
 * @version 1.0
 * @className TelegramBot
 * @since 1.0
 */
@Log4j2
@Configuration
public class TelegramBot implements SpringLongPollingBot, LongPollingSingleThreadUpdateConsumer {

    @Resource
    private BotConfig botConfig;
    @Resource
    private TelegramClient telegramClient;
    @Resource
    private UpdateDispatcher updateDispatcher;

    @Override
    public String getBotToken() {
        return botConfig.getToken();
    }

    @Override
    public LongPollingUpdateConsumer getUpdatesConsumer() {
        return this;
    }

    @Override
    public void consume(Update update) {
        try {
            PartialBotApiMethod<?> method = updateDispatcher.dispatch(update, telegramClient, botConfig).orElse(null);
            switch (method) {
                case EditMessageText editMessageText -> telegramClient.execute(editMessageText);
                case EditMessageMedia editMessageMedia -> telegramClient.execute(editMessageMedia);
                case BotApiMethod<?> botApiMethod -> telegramClient.execute(botApiMethod);
                case SendPhoto sendPhoto -> telegramClient.execute(sendPhoto);
                case SendDocument sendDocument -> telegramClient.execute(sendDocument);
                case null, default -> {
                }
            }

        } catch (TelegramApiException e) {
            log.error("Error executing command: {}", e.getMessage());
        }
    }
}
