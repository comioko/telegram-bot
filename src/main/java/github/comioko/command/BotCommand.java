package github.comioko.command;

import org.telegram.telegrambots.meta.api.methods.botapimethods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;

public interface BotCommand {
    /**
     * 判断命令是否匹配输入文本
     */
    boolean supports(String commandText);

    /**
     * 处理命令，并返回需要发送的消息对象
     */
    PartialBotApiMethod<?> execute(Update update);
}