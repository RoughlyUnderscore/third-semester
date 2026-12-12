package tasks.sixth.config;

import tasks.sixth.enums.Language;
import tasks.sixth.locale.Messages;

public class AppConfig {
  private final Messages messages;

  public AppConfig(final Language systemLanguage) {
    this.messages = new Messages(systemLanguage);
  }

  public Messages getMessages() {
    return messages;
  }
}