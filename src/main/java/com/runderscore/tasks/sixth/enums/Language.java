package com.runderscore.tasks.sixth.enums;

public enum Language {
  ENGLISH("en"),
  RUSSIAN("ru"),
  UNKNOWN(null);

  private final String language;
  Language(final String language) {
    this.language = language;
  }

  public static Language getLanguage(final String language) {
    for (Language l : Language.values()) {
      if (l.language != null && l.language.equals(language)) {
        return l;
      }
    }

    return Language.UNKNOWN;
  }
}
