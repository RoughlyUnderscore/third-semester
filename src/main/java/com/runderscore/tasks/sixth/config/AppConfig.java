package com.runderscore.tasks.sixth.config;

import com.runderscore.tasks.sixth.enums.Language;
import com.runderscore.tasks.sixth.locale.Messages;

public class AppConfig {
  private final Messages messages;

  public AppConfig(final Language systemLanguage) {
    this.messages = new Messages(systemLanguage);
  }

  public Messages getMessages() {
    return messages;
  }
}