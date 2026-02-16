package github.comioko.command.impl;

import github.comioko.command.BotCommand;
import github.comioko.config.BotConfig;
import github.comioko.constant.BotConstant;
import github.comioko.util.BotUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class HelloCommand implements BotCommand {

    @Resource
    private BotConfig config;

    @Override
    public boolean supports(String commandText) {
        return BotUtil.isThisCommand(BotConstant.HELLO, commandText.trim(), config);
    }

    @Override
    public SendMessage execute(Update update) {
        Long chatId = update.getMessage().getChatId();
        String firstName = update.getMessage().getFrom() != null ? update.getMessage().getFrom().getFirstName() : null;
        String text = (firstName == null || firstName.isBlank()) ? "Hello!" : ("Hello, " + firstName + "!");

        return SendMessage.builder()
                .chatId(chatId)
                .text(text)
                .build();
    }
}
