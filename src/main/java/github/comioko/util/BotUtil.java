package github.comioko.util;

import github.comioko.config.BotConfig;

/**
 * @author comioko
 * @version 1.0
 * @className BotUtil
 * @since 1.0
 */
public class BotUtil {
    public static boolean isThisCommand(String command, String commandText, BotConfig config) {
        if (commandText.contains("@")) {
            return (command + "@" + config.getUsername()).equals(commandText);
        }
        return command.equals(commandText);
    }
}
