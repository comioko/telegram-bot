package github.comioko.command.impl;

import github.comioko.command.BotCommand;
import github.comioko.config.BotConfig;
import github.comioko.constant.BotConstant;
import github.comioko.excutor.extend.DeleteMessageExecutor;
import github.comioko.util.BotUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;

@Slf4j
@Component
public class PingCommand implements BotCommand {

    @Resource
    private BotConfig config;

    @Resource
    private DeleteMessageExecutor deleteMessageExecutor;

    @Override
    public boolean supports(String commandText) {
        return BotUtil.isThisCommand(BotConstant.PING, commandText.trim(), config);
    }

    @Override
    public SendMessage execute(Update update) {
        Message message = update.getMessage();
        long chatId = message.getChatId();
        Integer userMessageId = update.getMessage().getMessageId();

        // 调用消息操作执行器删除该消息
        deleteMessageExecutor.execute(chatId, userMessageId);

        return SendMessage.builder()
                .chatId(chatId)
                .text("🏓")
                .build();
    }
}