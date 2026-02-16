package github.comioko.handler.impl;

import github.comioko.command.BotCommand;
import github.comioko.config.BotConfig;
import github.comioko.handler.UpdateHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.botapimethods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.util.List;
import java.util.Optional;

/**
 * @author comioko
 * @version 1.0
 * @className UpdateHandler
 * @since 1.0
 */
@Component
public class TextMessageHandler implements UpdateHandler {

    private final List<BotCommand> botCommands;

    @Autowired
    public TextMessageHandler(List<BotCommand> botCommands) {
        this.botCommands = botCommands;
    }

    @Override
    public boolean supports(Update update) {
        return update.hasMessage() && update.getMessage().hasText();
    }

    @Override
    public Optional<PartialBotApiMethod<?>> handle(Update update, TelegramClient client, BotConfig config) {
        String text = update.getMessage().getText().trim();

        Optional<BotCommand> commandOpt = botCommands.stream()
                .filter(cmd -> cmd.supports(text))
                .findFirst();

        return commandOpt.map(botCommand -> botCommand.execute(update));
    }
}